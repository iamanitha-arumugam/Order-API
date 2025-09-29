package com.springproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springproject.dto.CustomerDto;
import com.springproject.entity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer>{

	//public Customer findByEmail(String email);
	
	//public Customer findByEmailAndPwd(String email, String pwd);
	
}
