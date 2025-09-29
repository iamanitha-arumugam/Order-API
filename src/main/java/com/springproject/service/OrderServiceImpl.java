package com.springproject.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.springproject.dto.OrderItemsDto;
import com.springproject.dto.OrderRequest;
import com.springproject.dto.OrderResponse;
import com.springproject.entity.Customer;
import com.springproject.entity.OrderEntity;
import com.springproject.entity.OrderItems;
import com.springproject.entity.ShippingAddress;
import com.springproject.repository.CustomerRepo;
import com.springproject.repository.OrderItemRepository;
import com.springproject.repository.OrderRepository;
import com.springproject.repository.ShippingAddressRepo;

@Service
public class OrderServiceImpl {

	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private OrderItemRepository orderItemRepo;
	
	@Autowired
	private ShippingAddressRepo addressRepo;
	
	@Value("${razorpay.key.id}")
	private String razorPayKey;
	
	@Value("${razorpay.secret.key}")
	private String razorPaySecret;
	
	private RazorpayClient client;
	
	@Autowired   
	private ModelMapper mapper;// mapper is used to convert from one object to another object
	
	public OrderResponse createOrder(OrderRequest orderRequest) throws Exception{
		
		JSONObject orderReq=new JSONObject();
		
		orderReq.put("amount", orderRequest.getOrder().getTotalPrice()*100);	
		orderReq.put("currency","INR");
		orderReq.put("receipt", UUID.randomUUID().toString());//orderRequest.getEmail());
	//	orderReq.put("payment_capture", 1);
		
		this.client=new RazorpayClient(razorPayKey,razorPaySecret);
		
		//Create order in razorpay
		Order razorPayOrder=client.orders.create(orderReq);
		
		System.out.println(razorPayOrder);	
		
	//	orderDto.setRazorpayOrderId(razorPayOrder.get("id"));
	//	orderDto.setOrderStatus(razorPayOrder.get("status"));
				
		OrderEntity or=mapper.map(orderRequest, OrderEntity.class);
		
	//	or.setRazorpayOrderId(razorPayOrder.get("id"));
	//	or.setOrderStatus(razorPayOrder.get("status"));
		
		Customer cust=new Customer();
		
		cust.setName(orderRequest.getCustomer().getName());
		cust.setEmail(orderRequest.getCustomer().getEmail());
		cust.setPhNo(orderRequest.getCustomer().getPhNo());
		
		customerRepo.save(cust);
		
		ShippingAddress address=new ShippingAddress();
		
		address.setHouseNum(orderRequest.getAddress().getHouseNum());
		address.setStreet(orderRequest.getAddress().getStreet());
		address.setCity(orderRequest.getAddress().getCity());
		address.setState(orderRequest.getAddress().getState());
		address.setZipcode(orderRequest.getAddress().getZipcode());
		
		addressRepo.save(address);
		
		OrderEntity orderEntity =new OrderEntity();
		
		orderEntity.setEmail(orderRequest.getOrder().getEmail());
		orderEntity.setTotalPrice(orderRequest.getOrder().getTotalPrice());
		orderEntity.setTotalQuantity(orderRequest.getOrder().getTotalQuantity());
		
		orderEntity.setRazorpayOrderId(razorPayOrder.get("id"));
		orderEntity.setOrderStatus(razorPayOrder.get("status"));
		orderEntity.setOrderTrackingNum(razorPayOrder.get("receipt"));
		orderRepo.save(orderEntity);
		
		for (OrderItemsDto itemDto : orderRequest.getOrderItems()) {
            OrderItems item = new OrderItems();
            item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(itemDto.getUnitPrice());
            item.setImageUrl(itemDto.getImageUrl());
            item.setProductName(itemDto.getProductName());
            item.setOrder(orderEntity);
            orderItemRepo.save(item);
        }
		
		
		return new OrderResponse(
				razorPayOrder.get("id"),
				razorPayOrder.get("status"),
				UUID.randomUUID().toString()
				);
	}
	
	public List<OrderResponse> retrieveOrder(String email) {
		
		 List<OrderEntity> orders= orderRepo.findByEmail(email);
		 
		 if (orders == null || orders.isEmpty()) {
		        return null;
		    }

		 List<OrderResponse> li=new ArrayList<>();
		 
		
		 for (OrderEntity  order : orders) {
			OrderResponse res=new OrderResponse();
		 res.setRazorpayOrderId(order.getRazorpayOrderId());
		 res.setOrderStatus(order.getOrderStatus());
		 res.setOrderTrackingNumber(order.getOrderTrackingNum().toString());
		 li.add(res);		
		 }
		 return li;
		
	}
}
