package com.dev.angel.spapoc.rest.resource;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CarSaleResource {

    @NotBlank
    private String carType;
    @NotBlank
    private String carDescription;
    @NotNull
    private Integer sales;
}