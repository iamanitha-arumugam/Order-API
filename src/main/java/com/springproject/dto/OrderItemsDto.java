package com.springproject.dto;

import lombok.Data;

@Data
public class OrderItemsDto {

	
	//private Integer  orderItemId;  
	
	private String imageUrl;
	
	private Integer unitPrice;
	
	private Integer quantity;
	private String productName;
}
