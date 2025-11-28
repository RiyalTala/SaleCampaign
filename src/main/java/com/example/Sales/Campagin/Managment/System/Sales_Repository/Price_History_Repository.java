package com.example.Sales.Campagin.Managment.System.Sales_Repository;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Price_History;
import com.example.Sales.Campagin.Managment.System.Sales_Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface Price_History_Repository extends JpaRepository<Price_History,Integer> {
    @Query(value = "SELECT * FROM history WHERE product_id = :productId AND DATE(date) = DATE(:date) ORDER BY history_id DESC LIMIT 1", nativeQuery = true)
    Price_History findTopByProductIdAndDate(@Param("productId") int productId, @Param("date") Date date);

    @Query(value = "SELECT * FROM history WHERE product_id = :pid ORDER BY date DESC LIMIT 1", nativeQuery = true)
    Price_History findByProductIdOrderByDate(@Param("pid") int pid);

    @Query(value = "SELECT * FROM history WHERE product_id = :pid AND DATE(date) < DATE(:date) ORDER BY date DESC LIMIT 1", nativeQuery = true)
    Price_History findByProductIdAndBeforeDate(@Param("pid") int pid, @Param("date") Date date);
    @Query(value = "SELECT * FROM history WHERE product_id = :pid AND DATE(date) < DATE(:campaignStartDate) ORDER BY date DESC LIMIT 1", nativeQuery = true)
    Price_History findLastPriceBeforeCampaign(@Param("pid") int pid, @Param("campaignStartDate") Date campaignStartDate);



}
