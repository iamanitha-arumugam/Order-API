package com.springproject.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name="orders")
public class OrderEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="order_id")
	private Integer orderId;
	
	@Column(name="order_tracking_num")
	private String orderTrackingNum;
//	private Integer orderTrackingNum; changed this Type
	
	
	private String email;
	
	@Column(name="total_quantity")
	private Integer totalQuantity;
	
	@Column(name="total_price")
	private Integer totalPrice;
	
	@Column(name="order_status")
	private String orderStatus;                 
	
	@CreationTimestamp
	@Column(name="created_date")
	private LocalDate createdDate;
	
	@UpdateTimestamp
	@Column(name="updated_date")
	private LocalDate updatedDate;
	
	@Column(name="delivery_date")
	private LocalDate deliveryDate;
	
	@Column(name="payment_status")
	private String paymentStatus;
	
	@Column(name="razorpay_order_id")
	private String razorpayOrderId;                   
	
	@Column(name="razorpay_payment_id")
	private Integer razorpayPaymentId;                
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;
	
	@ManyToOne
	@JoinColumn(name="addr_id")
	private ShippingAddress shipAddr;         ;
}
