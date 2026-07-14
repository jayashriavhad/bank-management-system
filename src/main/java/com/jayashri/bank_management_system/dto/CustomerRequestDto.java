package com.jayashri.bank_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerRequestDto {

	    @NotBlank(message="name is required")
		private String name;
	    
	    @NotBlank(message="email is required")
	    @Email(message="please enter a valid email")
		private String email;
	    
	    @NotBlank(message="mobile no is required ")
	    @Pattern(regexp="^[0-9]{10}$", message="Mobile number must be 10 digits and please take only numbers")
		private String mobileNo;
		
		public CustomerRequestDto() {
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
