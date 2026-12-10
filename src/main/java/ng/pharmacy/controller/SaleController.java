package ng.pharmacy.controller;

import jakarta.validation.Valid;
import ng.pharmacy.dto.request.saleServiceRequests.CreateSaleRequest;
import ng.pharmacy.dto.response.saleServiceResponse.SaleResponse;
import ng.pharmacy.service.SaleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    public SaleResponse createSale(@Valid @RequestBody CreateSaleRequest request) {
        return saleService.createSale(request);
    }

    @GetMapping("/{id}")
    public SaleResponse getSale(@PathVariable String id) {
        return saleService.getSale(id);
    }
}