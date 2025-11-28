package com.example.Sales.Campagin.Managment.System.Sales_Controller;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Product;
import com.example.Sales.Campagin.Managment.System.Sales_Services.Product_Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class Product_Controller {
    @Autowired
    private Product_Services productServices;

    @PostMapping("/save")
    public ResponseEntity<?> saveproduct(@RequestBody Product product) {
      return   productServices.save(product);
    }

    @PostMapping("/saveall")
    public List<Product> saveallproduct(@RequestBody List<Product> product)
    {
        return productServices.saveall(product);
    }

    @GetMapping("/getproduct")
    public ResponseEntity<Page<Product>> getproduct(@RequestParam int page, @RequestParam int pagesize) {
        return productServices.getprodut(page, pagesize);
    }
}
