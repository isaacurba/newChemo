package ng.pharmacy.dto.response.medicineServiceResponse;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class SearchMedicineByBrandNameResponse {

    @Id
    private String id;
    private String userName;
    private String brandName;
    private String genericName;
    private int strength;
    private String dosageForm;
    private String manufacturer;
    private int unitPrice;
    private int quantityInStock;

 }
