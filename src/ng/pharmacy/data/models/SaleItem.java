package ng.pharmacy.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class SaleItem {
    @Id
    private int id;
    private Medicine medicine;
    private int quantity;
    private int sellingPrice;
}
