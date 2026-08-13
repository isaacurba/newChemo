package ng.pharmacy.service;

import ng.pharmacy.dto.request.medicineServiceRequests.AddMedicineRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByBrandNameRequest;
import ng.pharmacy.dto.request.medicineServiceRequests.SearchMedicineByGenericNameRequest;
import ng.pharmacy.dto.response.medicineServiceResponse.AddMedicineResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByBrandNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.SearchMedicineByGenericNameResponse;
import ng.pharmacy.dto.response.medicineServiceResponse.ViewMedicineDetailsResponse;

import java.util.List;

public interface MedicineService {
    AddMedicineResponse addMedicine(AddMedicineRequest request);
    List<SearchMedicineByBrandNameResponse> searchByBrandName(SearchMedicineByBrandNameRequest request);
    List<SearchMedicineByGenericNameResponse> searchByGenericName(SearchMedicineByGenericNameRequest request);
//    ViewMedicineDetailsResponse viewMedicineDetail(ViewMedicineDetailsRequest request);
}
