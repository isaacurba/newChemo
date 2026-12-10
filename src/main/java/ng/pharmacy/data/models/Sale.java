package ng.pharmacy.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "sales")
public class Sale {
    @Id
    private String id;
    private String username;
    private List<SaleItem> saleItems;
    private LocalDateTime dateTime;
    private long totalAmount;
}
