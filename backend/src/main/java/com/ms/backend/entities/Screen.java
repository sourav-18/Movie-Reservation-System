package com.ms.backend.entities;

import com.ms.backend.entities.types.MovieStatus;
import com.ms.backend.entities.types.ScreenStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="screens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Screen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;

    @OneToMany(mappedBy = "screen")
    private List<Seat> seats=new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScreenStatus status = ScreenStatus.ACTIVE;

    @ManyToOne
    @JoinColumn(name = "crated_by",updatable = false)
    private TheaterAdmin createdBy;
}
