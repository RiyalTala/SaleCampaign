package com.example.Sales.Campagin.Managment.System.Sales_Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Campagin")
public class Campagin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int campagin_id;

    @Column(name = "Title")
    private String title;
    @Column(name = "Start_Date")
    private Date startdate;

    @Column(name = "End_Date")
    private Date end_date;

    @Override
    public String toString() {
        return "Campagin{" +
                "campagin_id=" + campagin_id +
                ", title='" + title + '\'' +
                ", start_date=" + startdate +
                ", end_date=" + end_date +
                '}';
    }
    @JsonBackReference
    @OneToMany(mappedBy = "campagin", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Discount> productDiscounts;

    public Campagin() {
    }

    public Campagin(int campagin_id, String title, Date startdate, Date end_date, List<Discount> productDiscounts) {
        this.campagin_id = campagin_id;
        this.title = title;
        this.startdate = startdate;
        this.end_date = end_date;
        this.productDiscounts = productDiscounts;
    }

    public int getCampagin_id() {
        return campagin_id;
    }

    public void setCampagin_id(int campagin_id) {
        this.campagin_id = campagin_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getStartdate() {
        return startdate;
    }

    public void setStartdate(Date startdate) {
        this.startdate = startdate;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }

    public List<Discount> getProductDiscounts() {
        return productDiscounts;
    }

    public void setProductDiscounts(List<Discount> productDiscounts) {
        this.productDiscounts = productDiscounts;
    }
}
