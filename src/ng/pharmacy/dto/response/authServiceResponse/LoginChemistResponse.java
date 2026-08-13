package ng.pharmacy.dto.response.authServiceResponse;

import lombok.Data;

@Data
public class LoginChemistResponse {
    private String userName;
    private boolean isLoggedIn;

}
