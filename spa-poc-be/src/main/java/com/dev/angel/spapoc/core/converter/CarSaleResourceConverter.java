package com.dev.angel.spapoc.core.converter;

import com.dev.angel.spapoc.persistence.entity.CarSaleEntity;
import com.dev.angel.spapoc.rest.resource.CarSaleResource;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CarSaleResourceConverter implements Converter<CarSaleEntity, CarSaleResource> {

    @Override
    public CarSaleResource convert(CarSaleEntity source) {
        return CarSaleResource.builder()
                .sales(source.getSales())
                .carType(source.getCarType())
                .carDescription(source.getCarDescription())
                .build();
    }

    public List<CarSaleResource> convert(final List<CarSaleEntity> source) {
        List<CarSaleResource> converted = new ArrayList<>();
        for (CarSaleEntity s : source) {
            converted.add(convert(s));
        }

        return converted;
    }
}