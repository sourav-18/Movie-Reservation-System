package com.ms.backend.repositories;

import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ScreenSeatCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface ScreenSeatCategoryRepository extends JpaRepository<ScreenSeatCategory, Long> {
    Optional<ScreenSeatCategory> findByScreenAndCategory(Screen screen, String category);

    List<ScreenSeatCategory> findByScreen(Screen screen);

    @Query("""
            SELECT COUNT(id) FROM ScreenSeatCategory S
            WHERE S.screen=:screen AND id IN(:categoryIds)
            """)
    Integer matchingCategoryCount(@Param("screen") Screen screen,
                                  @Param("categoryIds") Set<Long> categoryIds
    );
}
