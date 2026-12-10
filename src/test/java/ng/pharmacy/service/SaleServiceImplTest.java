package ng.pharmacy.service;

import ng.pharmacy.data.models.Medicine;
import ng.pharmacy.data.models.Sale;
import ng.pharmacy.data.models.User;
import ng.pharmacy.data.repositories.MedicineRepo;
import ng.pharmacy.data.repositories.SaleRepo;
import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.saleServiceRequests.CreateSaleRequest;
import ng.pharmacy.dto.request.saleServiceRequests.SaleItemRequest;
import ng.pharmacy.exceptions.InsufficientStockException;
import ng.pharmacy.exceptions.InvalidRequestException;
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
class SaleServiceImplTest {

    @Mock
    private SaleRepo saleRepo;

    @Mock
    private MedicineRepo medicineRepo;

    @Mock
    private UserRepository userRepo;

    private SaleServiceImpl saleService;

    @BeforeEach
    void setUp() {
        saleService = new SaleServiceImpl(saleRepo, medicineRepo, userRepo);
        User user = new User();
        user.setUsername("chemist1");
        user.setLoggedIn(true);
        when(userRepo.findByUsername("chemist1")).thenReturn(user);
    }

    @Test
    void createSaleDeductsStockAndReturnsItemAndTotalSnapshots() {
        Medicine medicine = medicine("medicine-1", 10, 500);
        when(medicineRepo.findById("medicine-1")).thenReturn(Optional.of(medicine));
        when(saleRepo.save(any(Sale.class))).thenAnswer(invocation -> {
            Sale sale = invocation.getArgument(0);
            sale.setId("sale-1");
            return sale;
        });

        var response = saleService.createSale(saleRequest(2));

        assertEquals("sale-1", response.getId());
        assertEquals(1000L, response.getTotalAmount());
        assertEquals(2, response.getItems().get(0).getQuantity());
        assertEquals(8, medicine.getQuantityInStock());
        verify(medicineRepo).saveAll(any());
    }

    @Test
    void createSaleRejectsInsufficientStockWithoutWriting() {
        Medicine medicine = medicine("medicine-1", 1, 500);
        when(medicineRepo.findById("medicine-1")).thenReturn(Optional.of(medicine));

        assertThrows(InsufficientStockException.class, () -> saleService.createSale(saleRequest(2)));

        verify(medicineRepo, never()).saveAll(any());
        verify(saleRepo, never()).save(any(Sale.class));
    }

    @Test
    void createSaleRejectsDuplicateMedicineLinesBeforeWriting() {
        CreateSaleRequest request = saleRequest(1);
        request.setItems(List.of(item("medicine-1", 1), item("medicine-1", 1)));

        assertThrows(InvalidRequestException.class, () -> saleService.createSale(request));

        verify(medicineRepo, never()).saveAll(any());
        verify(saleRepo, never()).save(any(Sale.class));
    }

    private CreateSaleRequest saleRequest(int quantity) {
        CreateSaleRequest request = new CreateSaleRequest();
        request.setUserName(" CHEMIST1 ");
        request.setItems(List.of(item("medicine-1", quantity)));
        return request;
    }

    private SaleItemRequest item(String medicineId, int quantity) {
        SaleItemRequest request = new SaleItemRequest();
        request.setMedicineId(medicineId);
        request.setQuantity(quantity);
        return request;
    }

    private Medicine medicine(String id, int quantity, int price) {
        Medicine medicine = new Medicine();
        medicine.setId(id);
        medicine.setBrandName("Example brand");
        medicine.setGenericName("Example generic");
        medicine.setExpiryDate(LocalDate.now().plusYears(1));
        medicine.setQuantityInStock(quantity);
        medicine.setUnitPrice(price);
        return medicine;
    }
}