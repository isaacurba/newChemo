package ng.pharmacy.dto.request.medicineServiceRequests;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class SearchMedicineByGenericNameRequest {

    @NotBlank
    private String genericName;
}
