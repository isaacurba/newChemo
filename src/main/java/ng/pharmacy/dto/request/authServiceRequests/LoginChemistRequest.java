package ng.pharmacy.dto.request.authServiceRequests;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class LoginChemistRequest {

    @NotBlank
    private String userName;
    @NotBlank
    private String password;
}
