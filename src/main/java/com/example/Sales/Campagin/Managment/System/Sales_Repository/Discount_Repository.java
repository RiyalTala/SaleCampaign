package com.example.Sales.Campagin.Managment.System.Sales_Repository;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Discount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Discount_Repository extends JpaRepository<Discount,Integer> {
}
