package com.example.Sales.Campagin.Managment.System.Sales_Repository;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Product_Repository extends JpaRepository<Product,Integer> {
}
