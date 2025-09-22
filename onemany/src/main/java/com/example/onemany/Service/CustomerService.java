package com.example.onemany.Service;

import com.example.onemany.Entity.Customer;
import com.example.onemany.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerrepo;

    public void buy(Customer visit){
        customerrepo.save(visit);
    }
}
