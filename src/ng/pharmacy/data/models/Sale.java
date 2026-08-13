package ng.pharmacy.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class Sale {
    @Id
    private int id;
    private User user;
    private List<SaleItem> saleItems;
    private LocalDateTime dateTime;
    private int totalAmount;
}
