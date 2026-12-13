package com.ms.backend.filters;

import com.cloudinary.Api;
import com.ms.backend.dtos.response.ApiErrorResponseDto;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.User;
import com.ms.backend.entities.types.TheaterStatus;
import com.ms.backend.entities.types.UserStatus;
import com.ms.backend.repositories.TheaterRepository;
import com.ms.backend.repositories.UserRepository;
import com.ms.backend.services.JwtService;
import com.ms.backend.services.TheaterAdminService;
import com.ms.backend.services.TheaterService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final TheaterRepository theaterRepository;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer")) {
            token = authHeader.substring(7);
        }

        if (token != null && !token.isEmpty() && SecurityContextHolder.getContext().getAuthentication() == null) {
            if (!jwtService.isTokenExpired(token)) {
                Claims claims = jwtService.verifySignatureAdnExtractAllClaims(token);
                Long theaterId = claims.get("theater-id", Long.class);
                Long authId = claims.get("auth-id", Long.class);
                String role = claims.get("Role", String.class);
                if (role.equals("user")) {
                    User user = userRepository.findById(authId).orElse(null);
                    if (user == null || user.getStatus() == UserStatus.INACTIVE) {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        response.setContentType("application/json");
                        ApiErrorResponseDto errorResponse = new ApiErrorResponseDto
                                (404, "User not found or User status is not active");
                        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
                        return;
                    }
                    if (user.getCity() == null &&
                            !(request.getMethod().equals("PATCH")
                                    && request.getRequestURI().matches("/api/v1/users/city"))) {
                        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        response.setContentType("application/json");
                        ApiErrorResponseDto errorResponse = new ApiErrorResponseDto
                                (400, "You have to select city first");
                        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
                        return;
                    }
                    request.setAttribute("city-id", user.getCity().getId());
                }
                if (theaterId != null) {
                    Theater theater = theaterRepository.findById(theaterId).orElse(null);
                    if (theater == null || theater.getStatus() == TheaterStatus.INACTIVE) {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        response.setContentType("application/json");
                        ApiErrorResponseDto errorResponse = new ApiErrorResponseDto
                                (404, "Theater not found or Theater status is not active");
                        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
                        return;
                    } else {
                        request.setAttribute("theater-id", theaterId);
                    }
                }

                request.setAttribute("auth-id", authId);

                List<SimpleGrantedAuthority> simpleGrantedAuthorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(claims.getSubject(), null, simpleGrantedAuthorities);
                usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }
        }

        filterChain.doFilter(request, response);


    }
}
