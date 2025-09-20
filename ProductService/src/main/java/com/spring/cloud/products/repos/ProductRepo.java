package com.spring.cloud.products.repos;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.cloud.products.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

	Product findByName(String name);
	List<Product> findByPrice(BigDecimal price);

}
