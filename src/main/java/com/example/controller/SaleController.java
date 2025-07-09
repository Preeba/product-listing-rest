package com.example.controller;

import com.example.payload.SaleRequest;
import com.example.payload.SaleResponse;
import com.example.service.SaleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @PostMapping
    public SaleResponse createSale(@Valid @RequestBody SaleRequest request) {
        return service.createSale(request);
    }
}
