package com.springproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.RazorpayException;
import com.springproject.dto.OrderRequest;
import com.springproject.dto.OrderResponse;
import com.springproject.service.OrderServiceImpl;

@RestController
public class OrderController {

	@Autowired
	private OrderServiceImpl orderService;
	
	
	@PostMapping("/create/order")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) throws Exception {
        try {
            OrderResponse response = orderService.createOrder(request);
            return ResponseEntity.ok(response);
        } catch (RazorpayException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
	
	@GetMapping("/get/order/{email}")
	public ResponseEntity<List<OrderResponse>> retrieveOrder(@PathVariable("email") String email){
		List<OrderResponse> response=orderService.retrieveOrder(email);
		if(response!=null)
	    return ResponseEntity.ok(response);
		else
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	}
}
