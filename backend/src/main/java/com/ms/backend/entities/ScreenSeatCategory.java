package com.ms.backend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name="screen_seat_category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class ScreenSeatCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Screen screen;

    @Column(nullable = false)
    private String category;

    @ManyToOne
    @JoinColumn(name = "crated_by",nullable = false,updatable = false)
    private TheaterAdmin createdBy;

    @CreatedDate
    @Column(nullable = false)
    private LocalDateTime createdAt;
}
