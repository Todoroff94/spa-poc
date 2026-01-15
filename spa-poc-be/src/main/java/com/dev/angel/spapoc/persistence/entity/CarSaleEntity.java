package com.dev.angel.spapoc.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "carsales")
public class CarSaleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    @Column(name = "CAR_TYPE")
    private String carType;
    @Column(name = "CAR_DESCRIPTION")
    private String carDescription;
    @Column(name = "SALES")
    private Integer sales;
}