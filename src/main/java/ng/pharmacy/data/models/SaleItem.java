package ng.pharmacy.data.models;

import lombok.Data;

@Data
public class SaleItem {
    private String medicineId;
    private String brandName;
    private String genericName;
    private int quantity;
    private int unitPrice;
    private long lineTotal;
}
