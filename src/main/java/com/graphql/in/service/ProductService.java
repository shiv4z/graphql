package com.graphql.in.service;

import java.util.List;

import com.graphql.in.request.ProductRequest;
import com.graphql.in.response.ProductResponse;

public interface ProductService {

	public ProductResponse createProduct(ProductRequest product);

	public List<ProductResponse> fetchAllProducts();

	public ProductResponse fetchProductById(Integer productId);

}
