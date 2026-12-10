package ng.pharmacy.data.repositories;

import ng.pharmacy.data.models.Medicine;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MedicineRepo extends MongoRepository<Medicine, String> {

    List<Medicine> findByBrandNameContainingIgnoreCase(String brandName);
    List<Medicine> findByGenericNameContainingIgnoreCase(String genericName);
}
