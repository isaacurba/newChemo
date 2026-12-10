package ng.pharmacy.dto.request.saleServiceRequests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class SaleItemRequest {
    @NotBlank
    private String medicineId;

    @Positive
    private int quantity;
}