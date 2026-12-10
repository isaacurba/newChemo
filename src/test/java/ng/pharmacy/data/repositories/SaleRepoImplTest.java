package ng.pharmacy.data.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.data.mongodb.repository.MongoRepository;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SaleRepoContractTest {

    @Test
    void repositoryUsesSpringDataMongo() {
        assertTrue(MongoRepository.class.isAssignableFrom(SaleRepo.class));
    }
}