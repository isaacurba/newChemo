package ng.pharmacy.controller;

import ng.pharmacy.dto.request.medicineServiceRequests.AddMedicineRequest;
import ng.pharmacy.dto.response.medicineServiceResponse.AddMedicineResponse;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByBrandNameRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByGenericNameRequest;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByBrandNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByGenericNameResponse;
import ng.pharmacy.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/drug")
public class MedicineServiceController {

    @Autowired
    private final MedicineService medicineService;

    public MedicineServiceController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping("/add-drug")
    public AddMedicineResponse addMedicine(AddMedicineRequest request) {
        return medicineService.addMedicine(request);
    }

    @GetMapping("/search-brand-name")
    public List<SearchMedicineByBrandNameResponse> searchByBrandName(SearchMedicineByBrandNameRequest request) {
        return medicineService.searchByBrandName(request);
    }

    @GetMapping("/drugs/search-drug")
    public List<SearchMedicineByGenericNameResponse> searchByGenericName(SearchMedicineByGenericNameRequest request) {
        return medicineService.searchByGenericName(request);
    }
}