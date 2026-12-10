package ng.pharmacy.service;

import ng.pharmacy.data.models.Medicine;
import ng.pharmacy.data.models.User;
import ng.pharmacy.data.repositories.MedicineRepo;
import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.medicineServiceRequests.AddMedicineRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByBrandNameRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByGenericNameRequest;
import ng.pharmacy.exceptions.InvalidRequestException;
import ng.pharmacy.exceptions.MedicineNotFoundException;
import ng.pharmacy.exceptions.UserNotLoggedInException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicineServiceImplTest {

    @Mock
    private MedicineRepo medicineRepo;

    @Mock
    private UserRepository userRepo;

    private MedicineServiceImpl medicineService;

    @BeforeEach
    void setUp() {
        medicineService = new MedicineServiceImpl(medicineRepo, userRepo);
    }

    @Test
    void addMedicinePersistsInventoryForLoggedInUser() {
        User user = new User();
        user.setLoggedIn(true);
        when(userRepo.findByUsername("chemist1")).thenReturn(user);
        when(medicineRepo.save(any(Medicine.class))).thenAnswer(invocation -> {
            Medicine medicine = invocation.getArgument(0);
            medicine.setId("medicine-1");
            return medicine;
        });
        AddMedicineRequest request = validMedicineRequest();
        request.setUserName(" CHEMIST1 ");

        var response = medicineService.addMedicine(request);

        assertEquals("medicine-1", response.getId());
        assertEquals("Example brand", response.getBrandName());
        assertEquals(20, response.getQuantityInStock());
        verify(medicineRepo).save(any(Medicine.class));
    }

    @Test
    void addMedicineRejectsUserNotLoggedIn() {
        when(userRepo.findByUsername("chemist1")).thenReturn(null);

        assertThrows(UserNotLoggedInException.class, () -> medicineService.addMedicine(validMedicineRequest()));
        verify(medicineRepo, never()).save(any(Medicine.class));
    }

    @Test
    void addMedicineRejectsExpiryBeforeManufacture() {
        User user = new User();
        user.setLoggedIn(true);
        when(userRepo.findByUsername("chemist1")).thenReturn(user);
        AddMedicineRequest request = validMedicineRequest();
        request.setExpiryDate(LocalDate.now().minusDays(1));

        assertThrows(InvalidRequestException.class, () -> medicineService.addMedicine(request));
        verify(medicineRepo, never()).save(any(Medicine.class));
    }

    @Test
    void searchesBrandAndGenericNamesUsingCaseInsensitivePartialQueries() {
        Medicine medicine = new Medicine();
        medicine.setId("medicine-1");
        medicine.setBrandName("Example brand");
        medicine.setGenericName("Example generic");
        medicine.setStrength(250);
        when(medicineRepo.findByBrandNameContainingIgnoreCase("Exam")).thenReturn(List.of(medicine));
        when(medicineRepo.findByGenericNameContainingIgnoreCase("gene")).thenReturn(List.of(medicine));
        SearchMedicineByBrandNameRequest brandRequest = new SearchMedicineByBrandNameRequest();
        brandRequest.setBrandName("Exam");
        SearchMedicineByGenericNameRequest genericRequest = new SearchMedicineByGenericNameRequest();
        genericRequest.setGenericName("gene");

        assertEquals("Example brand", medicineService.searchByBrandName(brandRequest).get(0).getBrandName());
        assertEquals("Example generic", medicineService.searchByGenericName(genericRequest).get(0).getGenericName());
    }

    @Test
    void viewMedicineDetailsMapsFullRecordAndReportsMissingMedicine() {
        Medicine medicine = new Medicine();
        medicine.setId("medicine-1");
        medicine.setBrandName("Example brand");
        medicine.setExpiryDate(LocalDate.now().plusYears(2));
        when(medicineRepo.findById("medicine-1")).thenReturn(Optional.of(medicine));

        var response = medicineService.viewMedicineDetails("medicine-1");

        assertEquals("medicine-1", response.getId());
        assertEquals(medicine.getExpiryDate(), response.getExpiryDate());
        when(medicineRepo.findById("missing")).thenReturn(Optional.empty());
        assertThrows(MedicineNotFoundException.class, () -> medicineService.viewMedicineDetails("missing"));
    }

    private AddMedicineRequest validMedicineRequest() {
        AddMedicineRequest request = new AddMedicineRequest();
        request.setUserName("chemist1");
        request.setBrandName("Example brand");
        request.setGenericName("Example generic");
        request.setStrength(500);
        request.setDosageForm("Tablet");
        request.setManufacturer("Example manufacturer");
        request.setBatchNumber(12345);
        request.setManufactureDate(LocalDate.now().minusMonths(1));
        request.setExpiryDate(LocalDate.now().plusYears(2));
        request.setUnitPrice(500);
        request.setQuantityInStock(20);
        return request;
    }
}