package com.kalagrid.screen.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "screens")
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

    @Column(nullable = false)
    private Long theaterId;

    @Column(nullable = false)
    private String screenType;

    @Column(nullable = false)
    private Integer totalSeats;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
