package ng.pharmacy.dto.request.saleServiceRequests;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class CreateSaleRequest {
    @NotBlank
    private String userName;

    @NotEmpty
    @Valid
    private List<SaleItemRequest> items;
}