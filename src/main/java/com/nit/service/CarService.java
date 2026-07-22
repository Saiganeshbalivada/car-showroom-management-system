package com.nit.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.nit.entity.CarShowRoom;

public interface CarService {
	List<CarShowRoom> getall();
	CarShowRoom add(CarShowRoom csr);
	String update(int id,double price);
	CarShowRoom addShowRoom(int carid,int showroomid);
	String delete(int id);
	List<CarShowRoom> byBrand(String brand);
	CarShowRoom byModel(String model);
	List<CarShowRoom> byPrice(double price);
	List<CarShowRoom> byBrandAndPrice(String brand,double price);
	List<CarShowRoom> byPriceBetween(double min,double max);
	List<CarShowRoom> byBrandStartingWith(String brand);
	List<CarShowRoom> byBrandContaining(String brand);
	List<CarShowRoom> byBrandEndingWith(String brand);
	Page<CarShowRoom> getCars(int pageNo);
	List<CarShowRoom> sortByPriceAsc();
	List<CarShowRoom> sortByPriceDesc();
	List<CarShowRoom> sortByBrand();
	List<CarShowRoom> sortByBrandAndPriceAsc();
	

}
