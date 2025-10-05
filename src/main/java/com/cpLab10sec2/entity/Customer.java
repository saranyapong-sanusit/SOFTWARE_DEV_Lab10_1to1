package com.cpLab10sec2.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="customer")
public class Customer {

//	@Id
//	@GeneratedValue(strategy=GenerationType.AUTO)
//	private long id;
//	@Column(name="name")
//	private String name;
//	@Column(name="email")
//	private String email;
//	
//	private Address address;
	
	public Customer() {
		
	}
	
	public Customer(String name,String email) {
		this.name = name;
		this.email = email;
	}
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank @Size(max=100)
	private String name;

	@Email @Size(max=120) @Column(unique = true)
	private String email;

	@OneToOne(mappedBy= "customer",
			cascade = CascadeType.ALL,
			orphanRemoval = true,
			fetch = FetchType.LAZY)
	private Address address;

	public void setAddress(Address address) {
		if (address == null) {
			if (this.address != null) this.address.setCustomer(null);
				this.address = null;
		} else {
			address.setCustomer(this);
			this.address = address;
		}
	}
	
	public long getId() {return this.id;}

	public String getName() {return this.name;}

	public String getEmail() {return this.email;}
	
	public Address getAddress() {return this.address;}
	
	public void setId(Long id) {this.id = id;}

	public void setName(String name) {this.name = name;}
	
	public void setEmail(String email) { this.email = email;}
	
	public String toString() {return id+" : "+name;}
}