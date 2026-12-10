package ng.pharmacy.dto.response.medicineServiceResponse;

import lombok.Data;

@Data
public class AddMedicineResponse {
    private String id;
    private String brandName;
    private String genericName;
    private int quantityInStock;
}
