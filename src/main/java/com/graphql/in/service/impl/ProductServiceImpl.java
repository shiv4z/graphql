package com.graphql.in.service.impl;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.graphql.in.entity.ProductEntity;
import com.graphql.in.entity.ProductRepository;
import com.graphql.in.request.ProductRequest;
import com.graphql.in.response.ProductResponse;
import com.graphql.in.service.ProductService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;
	private final ModelMapper modelMapper;

	@Override
	public ProductResponse createProduct(ProductRequest product) {
		ProductEntity productEntity = modelMapper.map(product, ProductEntity.class);
		productRepository.save(productEntity);
		return modelMapper.map(productEntity, ProductResponse.class);
	}

	@Override
	public List<ProductResponse> fetchAllProducts() {
		return Optional.ofNullable(productRepository.findAll()).orElse(List.of()).stream()
				.map(product -> modelMapper.map(product, ProductResponse.class)).toList();
	}

	@Override
	public ProductResponse fetchProductById(Integer productId) {
		return productRepository.findById(productId)
	            .map(product -> modelMapper.map(product, ProductResponse.class))
	            .orElse(null);
	}

}
