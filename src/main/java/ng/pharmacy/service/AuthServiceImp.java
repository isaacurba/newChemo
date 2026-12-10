package ng.pharmacy.service;

import ng.pharmacy.data.models.User;
import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.authServiceRequests.LoginChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.LogoutChemistRequest;
import ng.pharmacy.dto.request.authServiceRequests.RegisterChemistRequest;
import ng.pharmacy.dto.response.authServiceResponse.LoginChemistResponse;
import ng.pharmacy.dto.response.authServiceResponse.LogoutChemistResponse;
import ng.pharmacy.dto.response.authServiceResponse.RegisterChemistResponse;
import ng.pharmacy.exceptions.InvalidPasswordException;
import ng.pharmacy.exceptions.UserExistException;
import ng.pharmacy.exceptions.UserNotFoundException;
import ng.pharmacy.exceptions.UserNotLoggedInException;
import ng.pharmacy.exceptions.InvalidRequestException;
import ng.pharmacy.utils.Mapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthServiceImp implements AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImp(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public RegisterChemistResponse registerChemist(RegisterChemistRequest request) {

        if (request == null) throw new InvalidRequestException("Registration details are required");
        String username = normalizeUsername(request.getUserName());
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new InvalidRequestException("Password is required");
        }
        if (request.getFullName() == null || request.getFullName().isBlank()) {
            throw new InvalidRequestException("Full name is required");
        }

        if (userRepo.findByUsername(username) != null) {
            throw new UserExistException("Username " + request.getUserName() + " already exists");
        }
        request.setUserName(username);
        User user = Mapper.mapToUser(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        User savedUser = userRepo.save(user);
        return Mapper.mapToUserResponse(savedUser);
    }


    @Override
    public LoginChemistResponse loginChemist(LoginChemistRequest request) {
        if (request == null || request.getPassword() == null || request.getPassword().isBlank()) {
            throw new InvalidRequestException("Username and password are required");
        }
        String username = normalizeUsername(request.getUserName());
        User user = userRepo.findByUsername(username);
        if (user == null) throw new UserNotFoundException("User " + username + " does not exist");

        String storedPassword = user.getPassword();
        boolean legacyPassword = storedPassword != null && !storedPassword.startsWith("$2");
        boolean passwordMatches = legacyPassword
                ? storedPassword != null && storedPassword.equals(request.getPassword())
                : storedPassword != null && passwordEncoder.matches(request.getPassword(), storedPassword);
        if (!passwordMatches) throw new InvalidPasswordException("Invalid email or password");

        if (legacyPassword) user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setLoggedIn(true);
        User savedUser = userRepo.save(user);
        return Mapper.mapLoginToUserResponse(savedUser);
    }

    @Override
    public LogoutChemistResponse logoutChemist(LogoutChemistRequest request) {
        if (request == null) throw new InvalidRequestException("Username is required");

        String username = normalizeUsername(request.getUserName());
        User user = userRepo.findByUsername(username);

        if (user == null) throw new UserNotFoundException("User " + username + " does not exist");
        if (!user.isLoggedIn()) throw new UserNotLoggedInException("User is not logged in");

        user.setLoggedIn(false);
        User savedUser = userRepo.save(user);
        return Mapper.mapLogoutToUserResponse(savedUser);
    }

    private String normalizeUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new InvalidRequestException("Username is required");
        }
        return username.trim().toLowerCase(Locale.ROOT);
    }

}
