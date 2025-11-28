package com.example.Sales.Campagin.Managment.System.Sales_Services;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Price_History;
import com.example.Sales.Campagin.Managment.System.Sales_Model.Product;
import com.example.Sales.Campagin.Managment.System.Sales_Repository.Price_History_Repository;
import com.example.Sales.Campagin.Managment.System.Sales_Repository.Product_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class Product_Services {
    @Autowired
    private Product_Repository productRepository;
    @Autowired
    private Price_History_Repository priceHistoryRepository;


    public ResponseEntity<Page<Product>> getprodut(int page, int pagesize) {
        try{
            Pageable pageable = PageRequest.of(page, pagesize);
            Page<Product> pageproduct=productRepository.findAll(pageable);
            return ResponseEntity.ok(pageproduct);
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    public ResponseEntity<?> save(Product product) {
        try {
            List<Price_History> priceHistoriesList = product.getPriceHistories();
            product.setPriceHistories(priceHistoriesList);
            productRepository.save(product);

            // history
            Price_History history = new Price_History();
            history.setProduct(product);
            history.setDate(new Date());
            history.setNewprice(product.getCurrent_price());
            history.setOldprice(product.getCurrent_price());

            priceHistoryRepository.save(history);


        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Exception :" + e.getMessage());
        }
        return ResponseEntity.ok().body("data save successFully");
    }

    public List<Product> saveall(List<Product> product) {
        return productRepository.saveAll(product);
    }
}
