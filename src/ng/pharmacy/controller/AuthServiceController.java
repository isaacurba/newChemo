package ng.pharmacy.controller;

import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.authServiceRequests.LoginChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.LogoutChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.RegisterChemistRequest;
import ng.pharmacy.dto.response.ApiResponse;
import ng.pharmacy.dto.response.authServiceResponse.LoginChemistResponse;
import ng.pharmacy.dto.response.authServiceResponse.LogoutChemistResponse;
import ng.pharmacy.dto.response.authServiceResponse.RegisterChemistResponse;
import ng.pharmacy.exceptions.InvalidPasswordException;
import ng.pharmacy.exceptions.OurChemoException;
import ng.pharmacy.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthServiceController {
    @Autowired
    private final AuthService authService;

    @Autowired
    private final UserRepository userRepo;

    public AuthServiceController(AuthService authService, UserRepository userRepo) {
        this.authService = authService;
        this.userRepo = userRepo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerChemist(@RequestBody RegisterChemistRequest request){
        try{
            RegisterChemistResponse response = authService.registerChemist(request);
            ResponseEntity<ApiResponse(response, HttpStatus.CREATED)>
        }catch (OurChemoException er){

        }
    }

    @PostMapping("/login")
    public LoginChemistResponse loginChemist(@RequestBody LoginChemistRequest request) throws InvalidPasswordException {
        return authService.loginChemist(request);
    }

    @PostMapping("/logout")
    public LogoutChemistResponse logoutChemist(@RequestBody LogoutChemistRequest request){
        return authService.logoutChemist(request);
    }
}
