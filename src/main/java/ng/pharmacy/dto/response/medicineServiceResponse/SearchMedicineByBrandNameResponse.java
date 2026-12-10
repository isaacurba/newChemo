package ng.pharmacy.dto.response.medicineServiceResponse;

import lombok.Data;

@Data
public class SearchMedicineByBrandNameResponse {

    private String id;
    private String brandName;
    private String genericName;
    private int strength;
    private String dosageForm;
    private String manufacturer;
    private int unitPrice;
    private int quantityInStock;

 }
