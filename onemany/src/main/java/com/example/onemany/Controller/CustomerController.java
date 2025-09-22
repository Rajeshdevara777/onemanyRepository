package com.example.onemany.Controller;

import com.example.onemany.Entity.Customer;
import com.example.onemany.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerserv;


    @PostMapping("/Api")
    public void sell(@RequestBody Customer cust){
        customerserv.buy(cust);
    }
}
