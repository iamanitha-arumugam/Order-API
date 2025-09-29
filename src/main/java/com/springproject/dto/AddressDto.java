package com.springproject.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class AddressDto {

	
        private Integer addrId;	
		private Integer houseNum;
		private String street;
		private String city;
		private String state;
		private Integer zipcode;
		private String country;
	
}
