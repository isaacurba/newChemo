//package ng.pharmacy.data.repositories;
//
//import ng.pharmacy.data.models.Sale;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class SaleRepoImplTest {
//
//    private SaleRepo saleRepo;
//    private Sale sale;
//
//    @BeforeEach
//    public void setUp() {
//        saleRepo = new SaleRepoImpl();
//        sale = new Sale();
//
//        saleRepo.clear();
//    }
//
//    @Test
//    public void create1SaleSaveAndCountIs1_Test() {
//
//        saleRepo.save(sale);
//
//        assertEquals(1, saleRepo.count());
//    }
//}