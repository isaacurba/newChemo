package ng.pharmacy.dto.response.medicineServiceResponse;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class AddMedicineResponse {
    @Id
    private String id;
    private String brandName;
    private String genericName;
    private int quantityInStock;
}
