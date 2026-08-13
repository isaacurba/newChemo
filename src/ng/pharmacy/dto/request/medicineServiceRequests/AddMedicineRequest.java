package ng.pharmacy.dto.request.medicineServiceRequests;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AddMedicineRequest {

    private String userName;
    private String genericName;
    private String brandName;
    private int strength;
    private String dosageForm;
    private String manufacturer;
    private int batchNumber;
    private LocalDate manufactureDate;
    private LocalDate expiryDate;
    private int unitPrice;
    private int quantityInStock;
}
