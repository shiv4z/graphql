package com.graphql.in.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
	
	private String name;

	private Double price;

	private String manufacturer;

	private Integer quantity;


}
