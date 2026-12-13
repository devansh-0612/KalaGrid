package com.kalagrid.theater.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "theaters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Theater {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;

    @Column(nullable = false, length = 100)
    private String address;

    @Column(nullable = false)
    private Long cityId;

    @Column(nullable = false)
    private Integer totalScreens;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
