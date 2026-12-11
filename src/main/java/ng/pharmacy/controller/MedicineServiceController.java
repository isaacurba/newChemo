package ng.pharmacy.controller;

import jakarta.validation.Valid;
import ng.pharmacy.dto.request.medicineServiceRequests.AddMedicineRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByBrandNameRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByGenericNameRequest;
import ng.pharmacy.dto.response.medicineServiceResponse.AddMedicineResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByBrandNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByGenericNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.ViewMedicineDetailsResponse;
import ng.pharmacy.service.MedicineService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/drug")
public class MedicineServiceController {

    private final MedicineService medicineService;

    public MedicineServiceController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping("/add-drug")
    public ResponseEntity<AddMedicineResponse> addMedicine(@Valid @RequestBody AddMedicineRequest request) {
        AddMedicineResponse response = medicineService.addMedicine(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/search-brand-name")
    public List<SearchMedicineByBrandNameResponse> searchByBrandName(
            @Valid @ModelAttribute SearchMedicineByBrandNameRequest request) {
        return medicineService.searchByBrandName(request);
    }

    @GetMapping("/drugs/search-drug")
    public List<SearchMedicineByGenericNameResponse> searchByGenericName(
            @Valid @ModelAttribute SearchMedicineByGenericNameRequest request) {
        return medicineService.searchByGenericName(request);
    }

    @GetMapping("/{id}")
    public ViewMedicineDetailsResponse viewMedicineDetails(@PathVariable String id) {
        return medicineService.viewMedicineDetails(id);
    }
}