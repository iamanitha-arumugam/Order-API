package com.springproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springproject.entity.ShippingAddress;

@Repository
public interface ShippingAddressRepo extends JpaRepository<ShippingAddress,Integer>{

//	public ShippingAddress findByaddrId(Integer addrId);
//	public List<ShippingAddress> findByCustomerCustomerId(Integer customerId);
}
