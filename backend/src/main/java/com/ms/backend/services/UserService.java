package com.ms.backend.services;

import com.ms.backend.entities.City;
import com.ms.backend.entities.User;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.repositories.CityRepository;
import com.ms.backend.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final CityRepository cityRepository;

    @Transactional
    public void updateCity(Long userId, Long cityId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new DataNotFoundException("User not found"));

        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new DataNotFoundException("City not found"));

        user.setCity(city);
    }

}
