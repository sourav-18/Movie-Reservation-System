package com.ms.backend.controllers;

import com.ms.backend.dtos.request.CityUpdateDto;
import com.ms.backend.dtos.response.ApiResponseDto;
import com.ms.backend.dtos.response.MovieDto;
import com.ms.backend.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PatchMapping("/city")
    public ResponseEntity<ApiResponseDto<Void>> cityUpdate(
            HttpServletRequest request,
            @RequestBody CityUpdateDto body

    ) {
        Long userId = (Long) request.getAttribute("auth-id");
        userService.updateCity(userId, body.getCityId());
        ApiResponseDto<Void> apiResponse =
                new ApiResponseDto<>(200, "City update successfully", null);
        return ResponseEntity.status(200).body(apiResponse);
    }
}
