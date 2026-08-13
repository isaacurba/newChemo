package ng.pharmacy.dto.request.authServiceRequests;

import lombok.Data;

@Data
public class RegisterChemistRequest {
    private String userName;
    private String password;
    private String fullName;
}
