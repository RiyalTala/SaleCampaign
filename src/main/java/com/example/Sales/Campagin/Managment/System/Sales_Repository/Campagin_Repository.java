package com.example.Sales.Campagin.Managment.System.Sales_Repository;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Campagin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface Campagin_Repository extends JpaRepository<Campagin, Integer> {
    @Query("SELECT c FROM Campagin c JOIN FETCH c.productDiscounts WHERE FUNCTION('DATE', c.startdate) = FUNCTION('DATE', :startdate)")
    List<Campagin> findAllByStartDate(@Param("startdate") Date startdate);
    @Query("SELECT c FROM Campagin c JOIN FETCH c.productDiscounts WHERE FUNCTION('DATE', c.end_date) = FUNCTION('DATE', :end_date  )")
    List<Campagin> findAllByEndDate(@Param("end_date") Date end_date);

}
