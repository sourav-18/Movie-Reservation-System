package com.ms.backend.mapper;

import com.ms.backend.dtos.request.ScreenCategoryCreateDto;
import com.ms.backend.dtos.response.ScreenSeatCategoryDto;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ScreenSeatCategory;
import com.ms.backend.entities.TheaterAdmin;

public class ScreenSeatCategoryMapper {
    public static ScreenSeatCategory toEntity(Screen screen, TheaterAdmin theaterAdmin,String category){
        return ScreenSeatCategory.builder()
                .screen(screen)
                .category(category)
                .createdBy(theaterAdmin)
                .build();
    }

    public static ScreenSeatCategoryDto toDto(ScreenSeatCategory entity){
        return ScreenSeatCategoryDto.builder()
                .id(entity.getId())
                .category(entity.getCategory())
                .screenId(entity.getScreen().getId())
                .createdBy(entity.getCreatedBy().getId())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
