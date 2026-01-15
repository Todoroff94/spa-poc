package com.dev.angel.spapoc.core.service;

import com.dev.angel.spapoc.persistence.repository.GridRepository;
import com.dev.angel.spapoc.core.converter.CarSaleEntityConverter;
import com.dev.angel.spapoc.core.converter.CarSaleResourceConverter;
import com.dev.angel.spapoc.persistence.entity.CarSaleEntity;
import com.dev.angel.spapoc.rest.resource.CarSaleResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GridService {

    private final GridRepository gridRepository;
    private final CarSaleEntityConverter entityConverter;
    private final CarSaleResourceConverter resourceConverter;

    @Autowired
    public GridService(final GridRepository gridRepository,
                       final CarSaleEntityConverter entityConverter,
                       final CarSaleResourceConverter resourceConverter) {
        this.gridRepository = gridRepository;
        this.entityConverter = entityConverter;
        this.resourceConverter = resourceConverter;
    }

    public void addGridRecord(final CarSaleResource resource) {
        final CarSaleEntity entity = entityConverter.convert(resource);

        if(entity == null) {
            throw new IllegalStateException("Cannot convert resource to entity");
        }
        gridRepository.save(entity);
    }

    public List<CarSaleResource> getGridRecords() {
        List<CarSaleEntity> entities = gridRepository.findAll();
        return resourceConverter.convert(entities);
    }
}
