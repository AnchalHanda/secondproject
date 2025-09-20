package com.spring.cloud.products.controllers;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.spring.cloud.products.clients.CouponClient;
import com.spring.cloud.products.model.Coupon;
import com.spring.cloud.products.model.Product;
import com.spring.cloud.products.repos.ProductRepo;

import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/productapi")
public class ProductController {

	@Autowired
	private ProductRepo productRepo;
	@Autowired
	private CouponClient couponClient;

	@RequestMapping(value = "/products", method = RequestMethod.POST)
	@Retry(name = "productapi", fallbackMethod = "productapifallback")
	public Product create(@RequestBody Product p) {
		Coupon coupon = couponClient.getCoupon(p.getCode());
		p.setPrice(p.getPrice().subtract(coupon.getDiscount()));
		return productRepo.save(p);

	}

	public Product productapifallback(Product p, Exception e) {
		System.out.println("*********************" + e.getMessage());
		return p;

	}

	@RequestMapping(value = "/products/{name}", method = RequestMethod.GET)
	public Product create(@PathVariable("name") String name) {
		return productRepo.findByName(name);

	}

	@RequestMapping(value = "/products/price/{price}", method = RequestMethod.GET)
	public List<Product> getByPrice(@PathVariable("price") BigDecimal price) {
		return productRepo.findByPrice(price);

	}

}
