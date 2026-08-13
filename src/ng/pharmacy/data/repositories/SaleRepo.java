package ng.pharmacy.data.repositories;

import ng.pharmacy.data.models.Sale;


public interface SaleRepo {
    Sale save(Sale sale);
    Sale findById(int id);
    int count();
    void clear();
}
