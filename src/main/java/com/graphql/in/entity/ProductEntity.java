package com.graphql.in.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PRODUCT")
public class ProductEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String name;

	private Double price;

	private String manufacturer;

	private Integer quantity;

	public ProductEntity(String name, Double price, String manufacturer, Integer quantity) {
		super();
		this.name = name;
		this.price = price;
		this.manufacturer = manufacturer;
		this.quantity = quantity;
	}
	
	

}
