package ng.pharmacy.dto.response.medicineServiceResponse;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ViewMedicineDetailsResponse {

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
