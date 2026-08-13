package ng.pharmacy.dto.request.medicineServiceRequests;

import lombok.Data;

@Data
public class SearchMedicineByGenericNameRequest {

    private String genericName;
}
