package com.jayashri.bank_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jayashri.bank_management_system.dto.AccountRequestDto;
import com.jayashri.bank_management_system.dto.AccountResponseDto;
import com.jayashri.bank_management_system.service.AccountService;

@RestController // this annotation Tells Spring Boot that this class handles REST API requests.
@RequestMapping("/accounts")
public class AccountController {
	
	@Autowired // inject another class
	private AccountService accountService;
	
	//save Account
	@PostMapping("/save") // create a new account
	public AccountResponseDto saveAccount(@RequestBody AccountRequestDto request) {
		return accountService.saveAccount(request);
		
	}
	
	//get all account 
	@GetMapping("/all") 
	public List<AccountResponseDto> getAllAccounts(){
		return accountService.getAllAccounts();
		
	}
	
	// @PathVariable -- Reads the id from the URL.
	//get account by id
	@GetMapping("/{id}")
	public AccountResponseDto getAccountById(@PathVariable Integer id) {
		return accountService.getAccountById(id);
		
	}
	
	//delete account
	@DeleteMapping("/{id}")
	public String deleteAccount(@PathVariable Integer id) {
		return accountService.deleteAccount(id);
		
	}
	
	

}
