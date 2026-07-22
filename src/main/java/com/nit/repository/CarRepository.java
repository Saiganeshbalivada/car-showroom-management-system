package com.nit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.CarShowRoom;

public interface CarRepository extends JpaRepository<CarShowRoom, Integer> {
	List<CarShowRoom> findByBrandIgnoreCase(String brand);
	CarShowRoom findByModelIgnoreCase(String model);
	List<CarShowRoom> findByPrice(double price);
	List<CarShowRoom> findByBrandAndPrice(String brand,double price);
	List<CarShowRoom> findByPriceBetween(double min,double max);
	List<CarShowRoom> findByBrandStartingWithIgnoreCase(String brand);
	List<CarShowRoom> findByBrandContainingIgnoreCase(String brand);
	List<CarShowRoom> findByBrandEndingWithIgnoreCase(String brand);
	

}
