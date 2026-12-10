package ng.pharmacy.service;

import ng.pharmacy.dto.request.saleServiceRequests.CreateSaleRequest;
import ng.pharmacy.dto.response.saleServiceResponse.SaleResponse;

public interface SaleService {
    SaleResponse createSale(CreateSaleRequest request);
    SaleResponse getSale(String id);
}