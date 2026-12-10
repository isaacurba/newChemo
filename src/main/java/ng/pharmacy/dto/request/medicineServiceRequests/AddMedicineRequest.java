package ng.pharmacy.dto.request.medicineServiceRequests;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

@Data
public class AddMedicineRequest {

    @NotBlank
    private String userName;
    @NotBlank
    private String genericName;
    @NotBlank
    private String brandName;
    @Positive
    private int strength;
    @NotBlank
    private String dosageForm;
    @NotBlank
    private String manufacturer;
    @Positive
    private int batchNumber;
    @NotNull
    private LocalDate manufactureDate;
    @NotNull
    private LocalDate expiryDate;
    @PositiveOrZero
    private int unitPrice;
    @PositiveOrZero
    private int quantityInStock;
}
