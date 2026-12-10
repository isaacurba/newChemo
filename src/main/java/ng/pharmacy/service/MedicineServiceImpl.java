package ng.pharmacy.service;

import ng.pharmacy.data.models.Medicine;
import ng.pharmacy.data.models.User;
import ng.pharmacy.data.repositories.MedicineRepo;
import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.medicineServiceRequests.AddMedicineRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByBrandNameRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByGenericNameRequest;
import ng.pharmacy.dto.response.medicineServiceResponse.AddMedicineResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByBrandNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByGenericNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.ViewMedicineDetailsResponse;
import ng.pharmacy.exceptions.InvalidRequestException;
import ng.pharmacy.exceptions.MedicineNotFoundException;
import ng.pharmacy.exceptions.UserNotLoggedInException;
import ng.pharmacy.utils.Mapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepo medicineRepo;
    private final UserRepository userRepo;

    public MedicineServiceImpl(MedicineRepo medicineRepo, UserRepository userRepo) {
        this.medicineRepo = medicineRepo;
        this.userRepo = userRepo;
    }

    @Override
    public AddMedicineResponse addMedicine(AddMedicineRequest request) {
        if (request == null) throw new InvalidRequestException("Medicine details are required");
        if (request.getExpiryDate() == null || request.getManufactureDate() == null
                || !request.getExpiryDate().isAfter(request.getManufactureDate())
                || request.getExpiryDate().isBefore(LocalDate.now())) {
            throw new InvalidRequestException("Expiry date must be after the manufacture date and not in the past");
        }
        String username = normalizeUsername(request.getUserName());
        User user = userRepo.findByUsername(username);
        if (user == null || !user.isLoggedIn()) throw new UserNotLoggedInException("User is not logged in");
        Medicine medicine = Mapper.mapToMedicine(request);
        Medicine savedMedicine = medicineRepo.save(medicine);
        return Mapper.mapToMedicineResponse(savedMedicine);
    }

    @Override
    public List<SearchMedicineByBrandNameResponse> searchByBrandName(SearchMedicineByBrandNameRequest request) {
        if (request == null || request.getBrandName() == null || request.getBrandName().isBlank()) {
            throw new InvalidRequestException("Brand name is required");
        }
        List<Medicine> medicines = medicineRepo.findByBrandNameContainingIgnoreCase(request.getBrandName().trim());
        return medicines.stream().map(Mapper::mapToSearchMedicineBrandNameResponse).toList();
    }

    @Override
    public List<SearchMedicineByGenericNameResponse> searchByGenericName(SearchMedicineByGenericNameRequest request) {
        if (request == null || request.getGenericName() == null || request.getGenericName().isBlank()) {
            throw new InvalidRequestException("Generic name is required");
        }
        List<Medicine> medicines = medicineRepo.findByGenericNameContainingIgnoreCase(request.getGenericName().trim());
        return medicines.stream().map(Mapper::mapToSearchMedicineGenericNameResponse).toList();
    }

    @Override
    public ViewMedicineDetailsResponse viewMedicineDetails(String id) {
        if (id == null || id.isBlank()) throw new InvalidRequestException("Medicine ID is required");
        Medicine medicine = medicineRepo.findById(id)
                .orElseThrow(() -> new MedicineNotFoundException("Medicine " + id + " does not exist"));
        return Mapper.mapToViewMedicineDetailsResponse(medicine);
    }

    private String normalizeUsername(String username) {
        if (username == null || username.isBlank()) throw new InvalidRequestException("Username is required");
        return username.trim().toLowerCase(Locale.ROOT);
    }
}
