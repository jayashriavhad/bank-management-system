package com.jayashri.bank_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jayashri.bank_management_system.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer>{

	/* repository layer is use for communicate the java code to backend */
}

