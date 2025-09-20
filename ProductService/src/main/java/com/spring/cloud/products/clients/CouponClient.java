package com.spring.cloud.products.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.spring.cloud.products.model.Coupon;

//@FeignClient("api-gateway")
@FeignClient("coupon-service")
public interface CouponClient {

	@RequestMapping(value = "/couponapi/coupons/{code}", method = RequestMethod.GET)
	public Coupon getCoupon(@PathVariable("code") String code);

}
