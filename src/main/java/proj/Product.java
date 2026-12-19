package proj;
import javax.persistence.*;
@Entity
public class Product {
    private int productID;
    private String name;
    private String area;
    private int qty;
    private double buyPrice;
    private double salePrice;

    @Id
    public int getProductID() { return productID;
    }

    public void setProductID(int newID) {
        productID = newID;
    }

    @Id
    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }


    @Id
    public String getArea() {
        return area;
    }

    public void setArea(String newArea) {
        area = newArea;
    }

    @Id
    public int getQty() {
        return qty;
    }

    public void setQty(int thisQty) {
        qty = thisQty;
    }

    @Id
    public double getBuyPrice() {
        return buyPrice;
    }

    public void setBuyPrice(double buyPrice) {
        this.buyPrice = buyPrice;
    }

    @Id
    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double sellPrice) {
        this.salePrice = sellPrice;
    }

}
