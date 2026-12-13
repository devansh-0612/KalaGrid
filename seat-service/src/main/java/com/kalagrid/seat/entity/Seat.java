package com.kalagrid.seat.entity;

import com.kalagrid.seat.enums.SeatType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long screenId;

    @Column(nullable = false)
    private String seatNumber;

    @Column(name = "seat_row")
    private String row;        // A, B, C...

    @Column(name = "seat_col")
    private Integer col;       // 1, 2, 3...

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatType seatType; // REGULAR, PREMIUM, RECLINER

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
