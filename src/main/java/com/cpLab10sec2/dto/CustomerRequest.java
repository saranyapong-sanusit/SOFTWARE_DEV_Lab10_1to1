package com.cpLab10sec2.dto;

import com.cpLab10sec2.entity.Address;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CustomerRequest {
	@NotBlank(message="customerName must not be blank")
	@JsonProperty("name")
	private String name;
	
	@NotBlank(message="Email must not be blank")
	@Email(message="Email must be valid")
	private String email;
	private AddressRequest address;
	public String getName() {
		return this.name;
	}
	
	public String getEmail() {
		return this.email;
	}

	public AddressRequest getAddress() {
		return this.address;
	}
	public void setName(String name) {
		this.name=name;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}	
	
	public void setAddress(AddressRequest address) {
		this.address = address;
	}
}

//public record CustomerRequest(String name, String email, AddressRequest address) {}