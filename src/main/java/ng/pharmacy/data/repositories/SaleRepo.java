package ng.pharmacy.data.repositories;

import ng.pharmacy.data.models.Sale;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SaleRepo extends MongoRepository<Sale, String> {
}
