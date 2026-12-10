package ng.pharmacy.controller;

import jakarta.validation.Valid;
import ng.pharmacy.dto.request.authServiceRequests.LoginChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.LogoutChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.RegisterChemistRequest;
import ng.pharmacy.dto.response.ApiResponse;
import ng.pharmacy.dto.response.authServiceResponse.LoginChemistResponse;
import ng.pharmacy.dto.response.authServiceResponse.LogoutChemistResponse;
import ng.pharmacy.dto.response.authServiceResponse.RegisterChemistResponse;
import ng.pharmacy.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthServiceController {
    private final AuthService authService;

    public AuthServiceController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerChemist(@Valid @RequestBody RegisterChemistRequest request) {

        RegisterChemistResponse response = authService.registerChemist(request);
        return new ResponseEntity<>(new ApiResponse(response, true), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> loginChemist(@Valid @RequestBody LoginChemistRequest request) {
        LoginChemistResponse response = authService.loginChemist(request);
        return new ResponseEntity<>(new ApiResponse(response, true), HttpStatus.OK);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse> logoutChemist(@Valid @RequestBody LogoutChemistRequest request) {
        LogoutChemistResponse response = authService.logoutChemist(request);
        return new ResponseEntity<>(new ApiResponse(response, true), HttpStatus.OK);
    }
}
