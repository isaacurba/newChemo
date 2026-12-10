package ng.pharmacy.dto.response.saleServiceResponse;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SaleResponse {
    private String id;
    private String username;
    private List<SaleItemResponse> items;
    private LocalDateTime dateTime;
    private long totalAmount;
}