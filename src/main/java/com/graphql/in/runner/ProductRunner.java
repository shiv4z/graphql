package com.graphql.in.runner;

import java.util.Arrays;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.graphql.in.entity.ProductEntity;
import com.graphql.in.entity.ProductRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductRunner implements ApplicationRunner {

	private final ProductRepository productRepo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
     		
		ProductEntity product1 = new ProductEntity("mouse", 100.0, "BMC", 10);
		ProductEntity product2 = new ProductEntity("keyboard", 400.0, "BMW", 40);
		ProductEntity product3 = new ProductEntity("car", 500000.0, "MARUTI", 1);
		ProductEntity product4 = new ProductEntity("monitor", 2000.0, "BYD", 10);
		productRepo.deleteAll();
		productRepo.saveAll(Arrays.asList(product1, product2, product3, product4));
	}

}
