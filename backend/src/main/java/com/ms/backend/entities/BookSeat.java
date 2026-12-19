package com.ms.backend.entities;

import com.ms.backend.entities.types.BookSeatStatus;
import com.ms.backend.entities.types.ShowTimeStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name = "book_seats", indexes = {
        @Index(name = "ind_book_status", columnList = "status")
})
public class BookSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "seat_id",nullable = false)
    private Seat seat;

    @ManyToOne
    @JoinColumn(name = "show_time_id",nullable = false)
    private ShowTime showTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookSeatStatus status;

    @CreatedDate
    @Column(nullable = false)
    private LocalDateTime createdAt;
}
