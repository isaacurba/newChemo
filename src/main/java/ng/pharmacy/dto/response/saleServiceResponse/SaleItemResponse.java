package ng.pharmacy.dto.response.saleServiceResponse;

import lombok.Data;

@Data
public class SaleItemResponse {
    private String medicineId;
    private String brandName;
    private String genericName;
    private int quantity;
    private int unitPrice;
    private long lineTotal;
}