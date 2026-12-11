package com.ms.backend.dtos.response;


import com.ms.backend.entities.Category;
import com.ms.backend.entities.types.MovieStatus;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieDto {
    private Long id;
    private String title;
    private String description;
    private String thumbnail;
    private int duration;
    private List<String> categories;
    private MovieStatus status;
    private String createdBy;
}
