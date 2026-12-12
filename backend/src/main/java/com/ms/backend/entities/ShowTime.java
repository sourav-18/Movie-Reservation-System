package com.ms.backend.entities;

import com.ms.backend.entities.types.SeatTypes;
import com.ms.backend.entities.types.ShowTimeStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(name = "show_times",indexes = {
        @Index(name = "ind_show_times_status",columnList = "Status"),
        @Index(name = "ind_show_times_date",columnList = "startDate"),
        @Index(name = "ind_show_times_stat_time",columnList = "startTime"),
})
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalTime startTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShowTimeStatus status;
}
