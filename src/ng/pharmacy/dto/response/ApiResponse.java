package ng.pharmacy.dto.response;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ApiResponse {
    private Object data;
    private boolean isSuccessful;
}
