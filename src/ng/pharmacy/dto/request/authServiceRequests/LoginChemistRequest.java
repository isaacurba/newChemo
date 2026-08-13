package ng.pharmacy.dto.request.authServiceRequests;

import lombok.Data;

@Data
public class LoginChemistRequest {

    private String userName;
    private String password;
}
