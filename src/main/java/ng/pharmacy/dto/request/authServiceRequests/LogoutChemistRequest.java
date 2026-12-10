package ng.pharmacy.dto.request.authServiceRequests;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class LogoutChemistRequest {
    @NotBlank
    private String userName;

}
