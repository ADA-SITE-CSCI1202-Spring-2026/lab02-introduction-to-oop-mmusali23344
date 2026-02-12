package week03.invoice;

public class Invoice {
    private String PartNumber;
    private String PartDescription;
    private int Quantity;
    private double PricePerItem;

    public Invoice(String partNumber, String partDescription, int quantity, double pricePerItem) {
        this.PartNumber = partNumber;
        this.PartDescription = partDescription;
        this.Quantity = quantity < 0 ? 0 : quantity;
        this.PricePerItem = pricePerItem < 0 ? 0.0 : pricePerItem;
    }

    public String getPartNumber() {
        return PartNumber;
    }

    public void setPartNumber(String partNumber) {
        this.PartNumber = partNumber;
    }

    public String getPartDescription() {
        return PartDescription;
    }

    public void setPartDescription(String partDescription) {
        this.PartDescription = partDescription;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        this.Quantity = quantity < 0 ? 0 : quantity;
    }

    public double getPricePerItem() {
        return PricePerItem;
    }

    public void setPricePerItem(double pricePerItem) {
        this.PricePerItem = pricePerItem < 0 ? 0.0 : pricePerItem;
    }
}
