package com.cpLab10sec2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cpLab10sec2.dto.AddressRequest;
import com.cpLab10sec2.dto.AddressResponse;
import com.cpLab10sec2.dto.CustomerRequest;
import com.cpLab10sec2.dto.CustomerResponse;
import com.cpLab10sec2.entity.Address;
import com.cpLab10sec2.entity.Customer;
import com.cpLab10sec2.repository.CustomerRepository;


@Service 
public class CustomerService {
	@Autowired
	private CustomerRepository repoCust;
	
	private AddressResponse mapAddressToResponse(Address address) {
	    if (address == null) return null; 
	    return new AddressResponse(
	        address.getId(),
	        address.getLine1(),
	        address.getLine2(),
	        address.getCity(),
	        address.getPostalCode(),
	        address.getCountry()
	    );
	}

	
	private AddressRequest mapAddressToRequest(Address a) {
		return new AddressRequest(a.getLine1(),a.getLine2(),a.getCity(),a.getPostalCode(),a.getCountry());
	}
	
//	private CustomerResponse mapToResponse(Customer cust) {
//	    AddressResponse addressResp = mapAddressToResponse(cust.getAddress()); // จะได้ null-safe
//	    return new CustomerResponse(cust.getId(), cust.getName(), cust.getEmail(), addressResp);
//	}

	private CustomerResponse mapToResponse(Customer cust) {
	    AddressResponse addressResp = null;
	    if (cust.getAddress() != null) {
	        addressResp = mapAddressToResponse(cust.getAddress());
	    }
	    return new CustomerResponse(cust.getId(), cust.getName(), cust.getEmail(), addressResp);
	}


	private Customer toEntity(CustomerRequest request) {
		Customer customer = new Customer();
		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		Address address = new Address();
		address.setLine1(request.getAddress().line1());
		address.setLine2(request.getAddress().line2());
		address.setCity(request.getAddress().city());
		address.setPostalCode(request.getAddress().postalCode());
		address.setCountry(request.getAddress().country());
		
		customer.setAddress(address);
		return customer;
	}
	
	public List<CustomerResponse> getCustomerList() {
	    List<Customer> customers = (List<Customer>) repoCust.findAll();
	    return customers.stream()
	        .map(c -> mapToResponse(c))
	        .toList();
	}

	public CustomerResponse getCustomerById(long id) {
		Customer customer = repoCust.findById(id).get();
		
		return mapToResponse(customer);
	}
	
//	public CustomerResponse save(CustomerRequest cust) {
//		Customer customer = toEntity(cust);
//		Address address = new Address();
//		repoCust.save(customer);
//		return mapToResponse(customer);
//	}
	
	public CustomerResponse save(CustomerRequest cust) {
	    Customer customer = toEntity(cust); // toEntity() สร้าง Address แล้ว
	    repoCust.save(customer);
	    return mapToResponse(customer);     // ตอนนี้ customer.getAddress() ไม่ null
	}

	
	public CustomerResponse addCustomer(CustomerRequest cust) {
	    Customer customer = toEntity(cust);
	    Customer custNew = repoCust.save(customer);
	    return new CustomerResponse(
	        custNew.getId(),
	        custNew.getName(),
	        custNew.getEmail(),
	        mapAddressToResponse(custNew.getAddress())
	    );
	}

	public CustomerResponse updateCustomer(long id, CustomerRequest custNew) {
		Customer custExist = repoCust.findById(id).orElseThrow( () -> new CustomerNotFoundException(id));
		custExist.setName(custNew.getName());
		custExist.setEmail(custNew.getEmail());
		Address address =custExist.getAddress();
		address.setLine1(custNew.getAddress().line1());
		address.setLine2(custNew.getAddress().line2());
		address.setCity(custNew.getAddress().city());
		address.setPostalCode(custNew.getAddress().postalCode());
		address.setCountry(custNew.getAddress().country());
		custExist.setAddress(address);
		repoCust.save(custExist);
		return mapToResponse(custExist);
//		return new CustomerResponse(custExist.getId(),
//				custExist.getName(), custExist.getEmail());
	}
	
	public void deleteCustomerById(long id ) {
		Customer cust = repoCust.findById(id).orElseThrow( () -> new CustomerNotFoundException(id));
		repoCust.delete(cust);
	}
}
 