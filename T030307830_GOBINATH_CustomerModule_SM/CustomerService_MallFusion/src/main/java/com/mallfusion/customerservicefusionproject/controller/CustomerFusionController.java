package com.mallfusion.customerservicefusionproject.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mallfusion.customerservicefusionproject.entity.CustomerFusion;
import com.mallfusion.customerservicefusionproject.service.CustomerFusionService;

@RestController
@RequestMapping("/api/customers")
public class CustomerFusionController {

    @Autowired
    private CustomerFusionService service;

    @PostMapping("/add")
    public CustomerFusion addCustomer(@RequestBody CustomerFusion customer) {
        return service.saveCustomer(customer);
    }

    @GetMapping("/all")
    public List<CustomerFusion> getCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public CustomerFusion getCustomer(@PathVariable Long id) {
        return service.getCustomerById(id);
    }
    
    @PutMapping("/update/{id}")
    public CustomerFusion updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerFusion customer) {

        return service.updateCustomer(id, customer);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return "Customer deleted successfully";
    }
}