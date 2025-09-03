package com.graphql.in.rest;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.graphql.in.request.ProductRequest;
import com.graphql.in.response.ProductResponse;
import com.graphql.in.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class GraphQLRestController {
	
	
	private final ProductService productService;
	
	@MutationMapping("createProduct")
	public ProductResponse createProduct(@Argument ProductRequest product){
		return productService.createProduct(product);
	}
	
	
	@QueryMapping("getAllProducts")
	public List<ProductResponse> fetchAllProducts(){
		return productService.fetchAllProducts();
	}
	
	@QueryMapping("getProduct")
	public ProductResponse fetchProduct(@Argument Integer productId){
		return productService.fetchProductById(productId);
	}
	
	

}
