package ng.pharmacy.service;

import ng.pharmacy.data.models.User;
import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.authServiceRequests.LoginChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.LogoutChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.RegisterChemistRequest;
import ng.pharmacy.exceptions.InvalidPasswordException;
import ng.pharmacy.exceptions.UserExistException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImpTest {

    @Mock
    private UserRepository userRepo;

    private AuthServiceImp authService;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @BeforeEach
    void setUp() {
        authService = new AuthServiceImp(userRepo, passwordEncoder);
    }

    @Test
    void registerNormalizesUsernameAndStoresHashedPassword() {
        when(userRepo.findByUsername("chemist1")).thenReturn(null);
        when(userRepo.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        RegisterChemistRequest request = new RegisterChemistRequest();
        request.setUserName(" Chemist1 ");
        request.setPassword("strong-password");
        request.setFullName("Example Chemist");

        var response = authService.registerChemist(request);

        assertEquals("chemist1", response.getUserName());
        verify(userRepo).save(argThat(user -> user.getUsername().equals("chemist1")
                && passwordEncoder.matches("strong-password", user.getPassword())));
    }

    @Test
    void registerRejectsDuplicateUsernameIgnoringCase() {
        when(userRepo.findByUsername("chemist1")).thenReturn(new User());
        RegisterChemistRequest request = new RegisterChemistRequest();
        request.setUserName("CHEMIST1");
        request.setPassword("strong-password");
        request.setFullName("Example Chemist");

        assertThrows(UserExistException.class, () -> authService.registerChemist(request));
        verify(userRepo, never()).save(any(User.class));
    }

    @Test
    void loginUpgradesLegacyPasswordAndPersistsLoggedInState() {
        User user = new User();
        user.setUsername("chemist1");
        user.setPassword("legacy-password");
        when(userRepo.findByUsername("chemist1")).thenReturn(user);
        when(userRepo.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        LoginChemistRequest request = new LoginChemistRequest();
        request.setUserName(" CHEMIST1 ");
        request.setPassword("legacy-password");

        var response = authService.loginChemist(request);

        assertTrue(response.isLoggedIn());
        assertTrue(passwordEncoder.matches("legacy-password", user.getPassword()));
        verify(userRepo).save(user);
    }

    @Test
    void loginRejectsWrongPassword() {
        User user = new User();
        user.setUsername("chemist1");
        user.setPassword(passwordEncoder.encode("right-password"));
        when(userRepo.findByUsername("chemist1")).thenReturn(user);
        LoginChemistRequest request = new LoginChemistRequest();
        request.setUserName("chemist1");
        request.setPassword("wrong-password");

        assertThrows(InvalidPasswordException.class, () -> authService.loginChemist(request));
        verify(userRepo, never()).save(any(User.class));
    }

    @Test
    void logoutNormalizesUsernameAndPersistsLoggedOutState() {
        User user = new User();
        user.setUsername("chemist1");
        user.setLoggedIn(true);
        when(userRepo.findByUsername("chemist1")).thenReturn(user);
        when(userRepo.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        LogoutChemistRequest request = new LogoutChemistRequest();
        request.setUserName(" CHEMIST1 ");

        var response = authService.logoutChemist(request);

        assertFalse(response.isLoggedIn());
        assertFalse(user.isLoggedIn());
        verify(userRepo).save(user);
    }
}