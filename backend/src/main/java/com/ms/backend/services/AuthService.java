package com.ms.backend.services;

import com.ms.backend.dtos.request.AdminLoginDto;
import com.ms.backend.dtos.request.TheaterAdminLoginDto;
import com.ms.backend.dtos.request.UserLoginDto;
import com.ms.backend.dtos.request.UserSignupDto;
import com.ms.backend.dtos.response.AdminDto;
import com.ms.backend.dtos.response.TheaterAdminDto;
import com.ms.backend.dtos.response.UserDto;
import com.ms.backend.entities.Admin;
import com.ms.backend.entities.EmailOtp;
import com.ms.backend.entities.TheaterAdmin;
import com.ms.backend.entities.User;
import com.ms.backend.entities.types.AdminStatus;
import com.ms.backend.entities.types.EmailOtpType;
import com.ms.backend.entities.types.TheaterAdminStatus;
import com.ms.backend.entities.types.UserStatus;
import com.ms.backend.exceptions.*;
import com.ms.backend.mapper.AuthMapper;
import com.ms.backend.mapper.UserMapper;
import com.ms.backend.repositories.AdminRepository;
import com.ms.backend.repositories.EmailOtpRepository;
import com.ms.backend.repositories.TheaterAdminRepository;
import com.ms.backend.repositories.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AdminRepository adminRepository;
    private final TheaterAdminRepository theaterAdminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthMapper authMapper;
    private final UserRepository userRepository;
    private final EmailOtpRepository emailOtpRepository;


    public AdminDto adminLogin(AdminLoginDto body) {
        Admin admin = adminRepository.findByEmail(body.getEmail()).orElse(null);
        if (admin == null || !passwordEncoder.matches(body.getPassword(), admin.getPassword())) {
            throw new DataNotFoundException("Admin not found");
        }
        if (admin.getStatus() != AdminStatus.ACTIVE) {
            throw new InActiveStatusException("Your account is inactive. Please contact support.", HttpStatus.FORBIDDEN);
        }

        HashMap<String, Object> claims = new HashMap<>();
        claims.put("auth-id", admin.getId());
        claims.put("Role", "admin");
        String token = jwtService.generateToken(admin.getId().toString(), claims);
        AdminDto adminDto = authMapper.toDto(admin);
        adminDto.setToken(token);
        return adminDto;
    }

    public TheaterAdminDto theaterAdminLogin(TheaterAdminLoginDto body) {
        TheaterAdmin theaterAdmin = theaterAdminRepository.findByEmail(body.getEmail()).orElse(null);
        if (theaterAdmin == null || !passwordEncoder.matches(body.getPassword(), theaterAdmin.getPassword())) {
            throw new DataNotFoundException("Admin not found");
        }
        if (theaterAdmin.getStatus() != TheaterAdminStatus.ACTIVE) {
            throw new InActiveStatusException("Your account is inactive. Please contact support.", HttpStatus.FORBIDDEN);
        }
        HashMap<String, Object> claims = new HashMap<>();
        claims.put("theater-id", theaterAdmin.getTheater().getId());
        claims.put("auth-id", theaterAdmin.getId());
        claims.put("Role", "theater-admin");
        String token = jwtService.generateToken(theaterAdmin.getId().toString(), claims);
        TheaterAdminDto theaterAdminDto = authMapper.toDto(theaterAdmin);
        theaterAdminDto.setToken(token);
        return theaterAdminDto;
    }

    @Transactional
    public UserDto userSignup(UserSignupDto body) {
        User isEmailExist = userRepository.findByEmail(body.getEmail()).orElse(null);
        if (isEmailExist != null) {
            throw new EmailAlreadyExistException("Email already exist");
        }
        LocalDateTime beforeTime = LocalDateTime.now().plusSeconds(-(2 * 60)); //2 min validation
        EmailOtp emailOtp = emailOtpRepository.findValidOtp(body.getOtp(), body.getEmail(), EmailOtpType.SIGNUP, beforeTime)
                .orElseThrow(() -> new InvalidOtpException(body.getOtp(), body.getEmail()));

        String hashPassword = passwordEncoder.encode(body.getPassword());
        User entity = UserMapper.toEntity(body, hashPassword);
        userRepository.save(entity);
        emailOtp.setUsed(true);

        HashMap<String, Object> claims = new HashMap<>();
        claims.put("auth-id", entity.getId());
        claims.put("Role", "user");
        String token = jwtService.generateToken(entity.getId().toString(), claims);
        UserDto userDto = UserMapper.toDto(entity);
        userDto.setToken(token);
        return userDto;
    }

    public UserDto userLogin(UserLoginDto body) {
        User user = userRepository.findByEmail(body.getEmail()).orElse(null);
        if (user == null || !passwordEncoder.matches(body.getPassword(), user.getPassword())) {
            throw new DataNotFoundException("User not found");
        }
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new InActiveStatusException("Your account is inactive. Please contact support.", HttpStatus.FORBIDDEN);
        }

        HashMap<String, Object> claims = new HashMap<>();
        claims.put("auth-id", user.getId());
        claims.put("Role", "user");
        String token = jwtService.generateToken(user.getId().toString(), claims);
        UserDto userDto = UserMapper.toDto(user);
        userDto.setToken(token);
        return userDto;

    }

}
