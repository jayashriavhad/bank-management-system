package com.jayashri.bank_management_system.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jayashri.bank_management_system.dto.CustomerRequestDto;
import com.jayashri.bank_management_system.dto.CustomerResponseDto;
import com.jayashri.bank_management_system.entity.Customer;
import com.jayashri.bank_management_system.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository customerRepository;

	public CustomerResponseDto saveCustomer(CustomerRequestDto request) {
		Customer customer = new Customer();
		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		customer.setMobileNo(request.getMobileNo());

		Customer savedCustomer = customerRepository.save(customer);

		CustomerResponseDto response = new CustomerResponseDto();
		response.setId(savedCustomer.getId());
		response.setName(savedCustomer.getName());
		response.setEmail(savedCustomer.getEmail());
		response.setMobileNo(savedCustomer.getMobileNo());

		return response;
	}

	public List<CustomerResponseDto> getAllCustomers() {

		List<Customer> customers = customerRepository.findAll();

		List<CustomerResponseDto> responseList = new ArrayList<>();

		for (Customer customer : customers) {

			CustomerResponseDto response = new CustomerResponseDto();

			response.setId(customer.getId());
			response.setName(customer.getName());
			response.setEmail(customer.getEmail());
			response.setMobileNo(customer.getMobileNo());

			responseList.add(response);
		}

		return responseList;
	}

	public CustomerResponseDto getCustomerById(Integer id) {

		Customer customer = customerRepository.findById(id).orElse(null);

		if (customer != null) {

			CustomerResponseDto response = new CustomerResponseDto();

			response.setId(customer.getId());
			response.setName(customer.getName());
			response.setEmail(customer.getEmail());
			response.setMobileNo(customer.getMobileNo());

			return response;
		}

		return null;
	}

	public CustomerResponseDto updateCustomerById(Integer id, CustomerRequestDto request) {

		Customer existingCustomer = customerRepository.findById(id).orElse(null);

		if (existingCustomer != null) {

			existingCustomer.setName(request.getName());
			existingCustomer.setEmail(request.getEmail());
			existingCustomer.setMobileNo(request.getMobileNo());

			Customer updatedCustomer = customerRepository.save(existingCustomer);

			CustomerResponseDto response = new CustomerResponseDto();

			response.setId(updatedCustomer.getId());
			response.setName(updatedCustomer.getName());
			response.setEmail(updatedCustomer.getEmail());
			response.setMobileNo(updatedCustomer.getMobileNo());

			return response;
		}

		return null;
	}

	public String deleteCustomer(Integer id) {
		customerRepository.deleteById(id);

		return "Customer Delete Successfully";

	}

}
