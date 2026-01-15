package com.dev.angel.spapoc.core.converter;

import com.dev.angel.spapoc.persistence.entity.CarSaleEntity;
import com.dev.angel.spapoc.rest.resource.CarSaleResource;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CarSaleEntityConverter implements Converter<CarSaleResource, CarSaleEntity> {
    @Override
    public CarSaleEntity convert(final CarSaleResource source) {

        return CarSaleEntity.builder()
                .sales(source.getSales())
                .carType(source.getCarType())
                .carDescription(source.getCarDescription())
                .build();
    }
}