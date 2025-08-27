package com.example.SpringBootKeycloak.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBootKeycloak.dto.Restaurant;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {
	
	@GetMapping
	@RequestMapping("/public/list")
	//@PreAuthorize("hasRole('user')")
	//Public API
	public List<Restaurant> getRestaurants(){
		List<Restaurant> restaurantList = new ArrayList<>();
		Restaurant restaurant = new Restaurant();
		restaurant.setRestaurantLocation("jaipur");
		restaurant.setRestaurantName("Marriot");
		restaurantList.add(restaurant);
		return restaurantList;
	}
	
	@GetMapping
	@PreAuthorize("hasRole('admin')")
	//admin can access
	public String createRestaurant() {
		return "This is admin API";
	}
	
	@GetMapping
	@RequestMapping("/menu")
	@PreAuthorize("hasRole('manager')")
	//manager can access
	public String createMenu() {
		return "This is manager API";
	}

}
