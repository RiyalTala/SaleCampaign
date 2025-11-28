package com.example.Sales.Campagin.Managment.System.Sales_Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "history")
public class Price_History {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int historyId;
    @Column(name="old_price")
    private Double oldprice;

    @Column(name = "new_price")
    private Double newprice;

    @Column(name = "Date")
    private Date date;
    @Column(name = "product_id")  // Ensure this matches the DB column name
    private Long productId;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "FProduct_id")
    private Product product;

    public Price_History(Double oldprice, Double newprice, Date date, Product product) {
        //this.historyId = historyId;
        this.oldprice = oldprice;
        this.newprice = newprice;
        this.date = date;
        this.product = product;
    }

    public Price_History() {

    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Double getOldprice() {
        return oldprice;
    }

    public void setOldprice(Double oldprice) {
        this.oldprice = oldprice;
    }

    public Double getNewprice() {
        return newprice;
    }

    public void setNewprice(Double newprice) {
        this.newprice = newprice;
    }

    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }


    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
