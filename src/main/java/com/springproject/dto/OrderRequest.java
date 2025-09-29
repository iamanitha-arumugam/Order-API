package com.springproject.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderRequest {

	private CustomerDto customer;
    private AddressDto address;
    private OrderDto order;
    private List<OrderItemsDto> orderItems;
}
