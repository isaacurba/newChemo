package ng.pharmacy.data.models;
import java.time.LocalDate;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "medicines")
public class Medicine {
    @Id
    private String id;
    private String brandName;
    private String genericName;
    private int strength;
    private String dosageForm;
    private String manufacturer;
    private int batchNumber;
    private LocalDate manufactureDate;
    private LocalDate expiryDate;
    private int unitPrice;
    private int quantityInStock;
}
