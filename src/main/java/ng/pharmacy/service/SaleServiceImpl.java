package ng.pharmacy.service;

import ng.pharmacy.data.models.Medicine;
import ng.pharmacy.data.models.Sale;
import ng.pharmacy.data.models.SaleItem;
import ng.pharmacy.data.models.User;
import ng.pharmacy.data.repositories.MedicineRepo;
import ng.pharmacy.data.repositories.SaleRepo;
import ng.pharmacy.data.repositories.UserRepository;
import ng.pharmacy.dto.request.saleServiceRequests.CreateSaleRequest;
import ng.pharmacy.dto.request.saleServiceRequests.SaleItemRequest;
import ng.pharmacy.dto.response.saleServiceResponse.SaleItemResponse;
import ng.pharmacy.dto.response.saleServiceResponse.SaleResponse;
import ng.pharmacy.exceptions.InsufficientStockException;
import ng.pharmacy.exceptions.InvalidRequestException;
import ng.pharmacy.exceptions.MedicineNotFoundException;
import ng.pharmacy.exceptions.SaleNotFoundException;
import ng.pharmacy.exceptions.UserNotLoggedInException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class SaleServiceImpl implements SaleService {

    private final SaleRepo saleRepo;
    private final MedicineRepo medicineRepo;
    private final UserRepository userRepo;

    public SaleServiceImpl(SaleRepo saleRepo, MedicineRepo medicineRepo, UserRepository userRepo) {
        this.saleRepo = saleRepo;
        this.medicineRepo = medicineRepo;
        this.userRepo = userRepo;
    }

    @Override
    @Transactional
    public SaleResponse createSale(CreateSaleRequest request) {
        if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new InvalidRequestException("A sale must contain at least one medicine");
        }

        String username = normalizeUsername(request.getUserName());
        User user = userRepo.findByUsername(username);
        if (user == null || !user.isLoggedIn()) {
            throw new UserNotLoggedInException("User is not logged in");
        }

        Set<String> medicineIds = new HashSet<>();
        List<Medicine> medicines = new ArrayList<>();
        for (SaleItemRequest itemRequest : request.getItems()) {
            if (itemRequest == null || itemRequest.getMedicineId() == null
                    || itemRequest.getMedicineId().isBlank() || itemRequest.getQuantity() <= 0) {
                throw new InvalidRequestException("Each sale item needs a medicine ID and positive quantity");
            }
            String medicineId = itemRequest.getMedicineId().trim();
            if (!medicineIds.add(medicineId)) {
                throw new InvalidRequestException("A medicine may only appear once in a sale");
            }
            Medicine medicine = medicineRepo.findById(medicineId)
                    .orElseThrow(() -> new MedicineNotFoundException("Medicine " + medicineId + " does not exist"));
            if (medicine.getExpiryDate() != null && medicine.getExpiryDate().isBefore(LocalDate.now())) {
                throw new InvalidRequestException("Expired medicine cannot be sold: " + medicineId);
            }
            if (medicine.getUnitPrice() < 0) {
                throw new InvalidRequestException("Medicine has an invalid price: " + medicineId);
            }
            if (medicine.getQuantityInStock() < itemRequest.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for medicine " + medicineId);
            }
            medicines.add(medicine);
        }

        Sale sale = new Sale();
        sale.setUsername(user.getUsername());
        sale.setDateTime(LocalDateTime.now());
        List<SaleItem> saleItems = new ArrayList<>();
        long totalAmount = 0;
        try {
            for (int i = 0; i < medicines.size(); i++) {
                Medicine medicine = medicines.get(i);
                int quantity = request.getItems().get(i).getQuantity();
                long lineTotal = Math.multiplyExact((long) medicine.getUnitPrice(), quantity);
                totalAmount = Math.addExact(totalAmount, lineTotal);

                SaleItem saleItem = new SaleItem();
                saleItem.setMedicineId(medicine.getId());
                saleItem.setBrandName(medicine.getBrandName());
                saleItem.setGenericName(medicine.getGenericName());
                saleItem.setQuantity(quantity);
                saleItem.setUnitPrice(medicine.getUnitPrice());
                saleItem.setLineTotal(lineTotal);
                saleItems.add(saleItem);

                medicine.setQuantityInStock(medicine.getQuantityInStock() - quantity);
            }
        } catch (ArithmeticException exception) {
            throw new InvalidRequestException("Sale total exceeds the supported range");
        }

        sale.setSaleItems(saleItems);
        sale.setTotalAmount(totalAmount);
        medicineRepo.saveAll(medicines);
        return toResponse(saleRepo.save(sale));
    }

    @Override
    public SaleResponse getSale(String id) {
        if (id == null || id.isBlank()) throw new InvalidRequestException("Sale ID is required");
        Sale sale = saleRepo.findById(id)
                .orElseThrow(() -> new SaleNotFoundException("Sale " + id + " does not exist"));
        return toResponse(sale);
    }

    private String normalizeUsername(String username) {
        if (username == null || username.isBlank()) throw new InvalidRequestException("Username is required");
        return username.trim().toLowerCase(Locale.ROOT);
    }

    private SaleResponse toResponse(Sale sale) {
        SaleResponse response = new SaleResponse();
        response.setId(sale.getId());
        response.setUsername(sale.getUsername());
        response.setDateTime(sale.getDateTime());
        response.setTotalAmount(sale.getTotalAmount());
        response.setItems(sale.getSaleItems().stream().map(item -> {
            SaleItemResponse itemResponse = new SaleItemResponse();
            itemResponse.setMedicineId(item.getMedicineId());
            itemResponse.setBrandName(item.getBrandName());
            itemResponse.setGenericName(item.getGenericName());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setUnitPrice(item.getUnitPrice());
            itemResponse.setLineTotal(item.getLineTotal());
            return itemResponse;
        }).toList());
        return response;
    }
}