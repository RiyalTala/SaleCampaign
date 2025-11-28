package com.example.Sales.Campagin.Managment.System.Sales_Controller;

import com.example.Sales.Campagin.Managment.System.Sales_Model.Campagin;
import com.example.Sales.Campagin.Managment.System.Sales_Services.CampaginServices;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/campagin")
public class CampaginController {

    @Autowired
    private CampaginServices campaginServices;

    @PostMapping("/savecampagin")
    public ResponseEntity<Campagin> savecampagin(@RequestBody Campagin campagin)
    {
        return campaginServices.savecampagin(campagin);
    }

    @Scheduled(cron = "0 14 16 * * *")
    public void applydiscount()
    {
        campaginServices.applydiscount();
    }
//    @Scheduled(cron = "0 29 16 * * *")
//    public void endofdiscount()
//    {
//        campaginServices.endCampaigns();
//    }
}
