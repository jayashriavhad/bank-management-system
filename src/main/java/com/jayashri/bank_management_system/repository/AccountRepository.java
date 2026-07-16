package com.jayashri.bank_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jayashri.bank_management_system.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {

	
}
