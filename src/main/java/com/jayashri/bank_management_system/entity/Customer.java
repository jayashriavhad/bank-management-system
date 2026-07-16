package com.jayashri.bank_management_system.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@Entity
@Table(name="customer")
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	
	private String email;
	
	private String mobileNo;
	
	@JsonManagedReference /* Avoids an infinite JSON loop when returning Customer and Account objects. */
	@OneToMany(mappedBy = "customer"
				, cascade = CascadeType.ALL)
	private List<Account>  account = new ArrayList<>();
	
	public Customer() {
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNo() {
	    return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
	    this.mobileNo = mobileNo;
	}
	
	
}
