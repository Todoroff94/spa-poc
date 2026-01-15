package com.dev.angel.spapoc.rest.controller;

import com.dev.angel.spapoc.core.service.GridService;
import com.dev.angel.spapoc.rest.resource.CarSaleResource;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grid")
@CrossOrigin(origins = "http://localhost:3000")
public class GridController {

    private final GridService gridService;

    public GridController(GridService gridService) {
        this.gridService = gridService;
    }

    @PostMapping()
    public ResponseEntity<Void> addGridRecord(@Valid @RequestBody final CarSaleResource resource) {
        gridService.addGridRecord(resource);
        return ResponseEntity.ok().build();
    }

    @GetMapping()
    public ResponseEntity<List<CarSaleResource>> getRecords() {
        return ResponseEntity.ok(gridService.getGridRecords());
    }
}