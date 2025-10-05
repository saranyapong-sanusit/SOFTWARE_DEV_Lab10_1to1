package com.cpLab10sec2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.ForeignKey;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name="address", uniqueConstraints = @UniqueConstraint(name="ud_addresses_customer",columnNames = "customer_id"))
public class Address {
	@Id @GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	@NotBlank @Size(max=120) private String line1;
	@Size(max=120) private String line2;
	@NotBlank @Size(max=80) private String city;
	@Size(max=20) private String postalCode;
	@Size(max=80) private String country;
	@OneToOne
	@JoinColumn(name="customer_id", nullable=false, unique=true, 
	 foreignKey = @ForeignKey(name="fk_address_customer"))
	private Customer customer;
	void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Customer getCustomer() {
		return this.customer;
	}
	public Address() {}
	
	//getter 
	public long getId() {return this.id;
	}
	public String getLine1() {
		return this.line1;
	}
	public String getLine2() {
		return this.line2;
	}
	public String getPostalCode() {
		return this.postalCode;
	}
	public String getCity() {
		return this.city;
	}
	public String getCountry() {
		return this.country;
	}
	
	//setter
	public void setLine1(String line1) {
		this.line1 = line1;
	}
	public void setLine2(String line2) {
		this.line2 = line2;
	}
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
}
