package com.example.Sales.Campagin.Managment.System.Sales_Model;

import com.example.Sales.Campagin.Managment.System.Sales_Services.Product_Services;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "Discount")
public class Discount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int did;

    @Column(name = "Discount")
    private int discount;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "campagin_id")
    private Campagin campagin;

   // @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "pid")
    private Product product;

    public Discount() {
    }

    public Discount(int did, int discount, Campagin campagin, Product product) {
        this.did = did;
        this.discount = discount;
        this.campagin = campagin;
        this.product = product;
    }

    public int getDid() {
        return did;
    }

    public void setDid(int did) {
        this.did = did;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    public Campagin getCampagin() {
        return campagin;
    }

    public void setCampagin(Campagin campagin) {
        this.campagin = campagin;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
