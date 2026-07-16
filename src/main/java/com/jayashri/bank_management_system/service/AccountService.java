package com.jayashri.bank_management_system.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jayashri.bank_management_system.dto.AccountResponseDto;
import com.jayashri.bank_management_system.dto.AccountRequestDto;
import com.jayashri.bank_management_system.entity.Account;
import com.jayashri.bank_management_system.entity.Customer;
import com.jayashri.bank_management_system.repository.AccountRepository;
import com.jayashri.bank_management_system.repository.CustomerRepository;

@Service
public class AccountService {

	private static final int ArrayList = 0;

	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private CustomerRepository customerRepository;

	//save Account
	public AccountResponseDto saveAccount(AccountRequestDto request) {
		Customer customer = customerRepository.findById(request.getCustomerId()).orElse(null);

		if (customer == null) {
			return null;
		}
		
		Account account = new Account();
		
		account.setAccountNumber(request.getAccountNumber());
		account.setAccountType(request.getAccountType());
		account.setBalance(request.getBalance());
		account.setCustomer(customer);
		
		Account saveAccount = accountRepository.save(account);
		
		AccountResponseDto response = new AccountResponseDto();
		
		response.setAccountId(saveAccount.getAccountid());
		response.setAccountNumber(saveAccount.getAccountNumber());
		response.setAccountType(saveAccount.getAccountType());
		response.setBalance(saveAccount.getBalance());
		response.setAccountName(saveAccount.getCustomer().getName());
		
		return response;
	};
	
	//get All Account
	public List<AccountResponseDto> getAllAccounts(){
		List<Account> accounts = accountRepository.findAll();
		
		List<AccountResponseDto> responseList = new ArrayList<>();
		
		for(Account account : accounts) {
			
			AccountResponseDto response = new AccountResponseDto();
			
			response.setAccountId(account.getAccountid());
			response.setAccountName(account.getCustomer().getName());
			response.setAccountNumber(account.getAccountNumber());
			response.setAccountType(account.getAccountType());
			response.setBalance(account.getBalance());
			
			responseList.add(response);			
		}
		
		return responseList;
		
	};

	//Get Account by id 
	public AccountResponseDto getAccountById(Integer id) {
		Account account = accountRepository.findById(id).orElse(null);
		
		if (account == null)
		{
			return null;
		}
		
		AccountResponseDto response = new AccountResponseDto();
	    
		response.setAccountId(account.getAccountid());
		response.setAccountNumber(account.getAccountNumber());
		response.setAccountType(account.getAccountType());
		response.setBalance(account.getBalance());
		response.setAccountName(account.getCustomer().getName());
		
		return response;
	};

	//Delete Account
	public String deleteAccount(Integer id) {
		
		accountRepository.deleteById(id);
		
		return "Account Deleted Successfully !";
	};

}
