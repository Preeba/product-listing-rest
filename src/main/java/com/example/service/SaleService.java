package com.example.service;

import com.example.payload.SaleRequest;
import com.example.payload.SaleResponse;
import org.springframework.stereotype.Service;

@Service
public interface SaleService {
    SaleResponse createSale(SaleRequest request);
}
