package com.jayashri.bank_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jayashri.bank_management_system.dto.CustomerRequestDto;
import com.jayashri.bank_management_system.dto.CustomerResponseDto;
import com.jayashri.bank_management_system.entity.Customer;
import com.jayashri.bank_management_system.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customer")
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	@PostMapping("/save")
	public CustomerResponseDto saveCustomer(@Valid @RequestBody CustomerRequestDto request) {
		return customerService.saveCustomer(request);
	}
	
	@GetMapping("/all")
	public List<CustomerResponseDto> getAllCustomer() {
		return customerService.getAllCustomers();
	}

	@GetMapping("/{id}")
	public CustomerResponseDto getCustomerById(@PathVariable Integer id) {
		return customerService.getCustomerById(id);
	}

	@PutMapping("/update/{id}")
	public CustomerResponseDto updateCustomer(@PathVariable Integer id, @Valid @RequestBody CustomerRequestDto request) {
		return customerService.updateCustomerById(id, request);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Integer id) {
		return customerService.deleteCustomer(id);
	}
}
