package com.example.Sales.Campagin.Managment.System.Sales_Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pid;

    @Column(name = "Product_Name")
    private String pname;

    @Column(name = "MRP")
    private Double mrp;

    @Column(name = "Current_Price")
    private Double current_price;


    @Column(name = "Quantity")
    private int quantity;

    @JsonIgnore
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     private List<Price_History> priceHistories;



    public Product() {
    }

    public Product(int pid, String pname, Double MRP, Double current_price, int discountrate, int quantity, List<Price_History> priceHistories) {
        this.pid = pid;
        this.pname = pname;
        this.mrp = MRP;
        this.current_price = current_price;
   //     this.discountrate = discountrate;
        this.quantity = quantity;
        this.priceHistories = priceHistories;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getCurrent_price() {
        return current_price;
    }

    public void setCurrent_price(Double current_price) {
        this.current_price = current_price;
    }



    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public List<Price_History> getPriceHistories() {
        return priceHistories;
    }

    public void setPriceHistories(List<Price_History> priceHistories) {
        this.priceHistories = priceHistories;
    }

//    public List<Discount> getDiscounts() {
//        return discounts;
//    }
//
//    public void setDiscounts(List<Discount> discounts) {
//        this.discounts = discounts;
//    }
}
