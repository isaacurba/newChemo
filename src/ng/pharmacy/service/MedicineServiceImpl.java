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
import ng.pharmacy.exceptions.UserNotLoggedInException;
import ng.pharmacy.utils.Mapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MedicineServiceImpl implements  MedicineService {

    private final MedicineRepo medicineRepo;
    private final UserRepository userRepo;

    public MedicineServiceImpl(MedicineRepo medicineRepo, UserRepository userRepo) {
        this.medicineRepo = medicineRepo;
        this.userRepo = userRepo;
    }

    @Override
    public AddMedicineResponse addMedicine(AddMedicineRequest request) {
        User user = userRepo.findByUsername(request.getUserName());
        if (user == null || !user.isLoggedIn()) throw new UserNotLoggedInException("User is not logged in");
        Medicine medicine = Mapper.mapToMedicine(request);
        Medicine savedMedicine = medicineRepo.save(medicine);
        return Mapper.mapToMedicineResponse(savedMedicine);
    }

    @Override
    public List<SearchMedicineByBrandNameResponse> searchByBrandName(SearchMedicineByBrandNameRequest request) {
        List<Medicine> medicines = medicineRepo.searchByBrandName(request.getBrandName());
        List<SearchMedicineByBrandNameResponse> responseList = new ArrayList<>();

        for (Medicine medicine : medicines) {
            responseList.add(Mapper.mapToSearchMedicineBrandNameResponse(medicine));
        }
        return responseList;
    }

    @Override
    public List<SearchMedicineByGenericNameResponse> searchByGenericName(SearchMedicineByGenericNameRequest request) {
        List<Medicine> medicines = medicineRepo.searchByGenericName(request.getGenericName());
        List<SearchMedicineByGenericNameResponse> responseList = new ArrayList<>();

        for (Medicine medicine  : medicines) {
            responseList.add(Mapper.mapToSearchMedicineGenericNameResponse(medicine));
        }
        return responseList;
    }

//    @Override
//    public ViewMedicineDetailsResponse viewMedicineDetail(ViewMedicineDetailsRequest request) {
//        return null;
//    }
}
