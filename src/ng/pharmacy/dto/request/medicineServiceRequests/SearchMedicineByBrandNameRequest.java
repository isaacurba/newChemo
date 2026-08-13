package ng.pharmacy.dto.request.medicineServiceRequests;

import lombok.Data;

@Data
public class SearchMedicineByBrandNameRequest {
    private String brandName;
}