package com.example.Sales.Campagin.Managment.System.Sales_Services;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Campagin;
import com.example.Sales.Campagin.Managment.System.Sales_Model.Discount;
import com.example.Sales.Campagin.Managment.System.Sales_Model.Price_History;
import com.example.Sales.Campagin.Managment.System.Sales_Model.Product;
import com.example.Sales.Campagin.Managment.System.Sales_Repository.Campagin_Repository;
import com.example.Sales.Campagin.Managment.System.Sales_Repository.Discount_Repository;
import com.example.Sales.Campagin.Managment.System.Sales_Repository.Price_History_Repository;
import com.example.Sales.Campagin.Managment.System.Sales_Repository.Product_Repository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CampaginServices {
    @Autowired
    private Campagin_Repository campaginRepository;

    @Autowired
    private Discount_Repository discountRepository;

    @Autowired
    private Product_Repository productRepository;

    @Autowired
    private Price_History_Repository priceHistoryRepository;
    
    public ResponseEntity<Campagin> savecampagin(Campagin campagin) {
        try {
            campaginRepository.save(campagin);
            for (Discount discount : campagin.getProductDiscounts()) {
                discount.setCampagin(campagin);
                discountRepository.save(discount);
            }
            return ResponseEntity.status(HttpStatus.OK).body(campagin);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    @Scheduled(cron = "0 15 18    * * ?")
    public void applydiscount() {
        System.out.println("Campagin is started" + new Date());
        Date end_date = new Date();
        List<Campagin> sale = campaginRepository.findAllByStartDate(end_date);

        for (Campagin campagin : sale) {
            System.out.println("loop");
            List<Discount> productdiscount = campagin.getProductDiscounts();

            for (Discount discount : productdiscount) {
                Product product = productRepository.findById(discount.getProduct().getPid()).orElse(null);
                if (product != null) {
                    double oldprice = product.getCurrent_price();
                    double discountamount = (oldprice * discount.getDiscount()) / 100;
                    double newprice = oldprice - discountamount;
                    System.out.println("Product ID: " + product.getPid());
                    System.out.println("Old Price: " + oldprice);
                    System.out.println("Discount: " + discount.getDiscount());
                    System.out.println("Discount Amount: " + discountamount);
                    System.out.println("New Price: " + newprice);


                    if (newprice >= 0) {
                        product.setCurrent_price(newprice);
                        productRepository.save(product);
                        priceHistoryRepository.save(new Price_History(oldprice, newprice, new Date(), product));
                    }
                }
            }
        }
    }

    @Transactional
    @Scheduled(cron = "0 14 18 * * ?")
    public void endCampaign() {
        System.out.println("Checking for ended campaigns: " + new Date());

        List<Campagin> endedCampaigns = campaginRepository.findAllByEndDate(new Date());

        for (Campagin campagin : endedCampaigns) {
            System.out.println("Ending campaign: " + campagin.getCampagin_id());

            List<Discount> productDiscounts = new ArrayList<>(campagin.getProductDiscounts()); // Ensure lazy loading works

            for (Discount discount : productDiscounts) {
                Product product = productRepository.findById(discount.getProduct().getPid()).orElse(null);
                if (product != null) {
                    double discountedPrice = product.getCurrent_price();
                    double originalPrice = discountedPrice / (1 - (discount.getDiscount() / 100.0));

                    System.out.println("Restoring original price for Product ID: " + product.getPid());

                    product.setCurrent_price(originalPrice);
                    productRepository.save(product);

                    // Save price change history
                    priceHistoryRepository.save(new Price_History(discountedPrice, originalPrice, new Date(), product));
                }
            }
        }
    }
}

