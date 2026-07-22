package com.nit.service;

import java.awt.print.Pageable;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nit.entity.CarShowRoom;
import com.nit.entity.ShowRoom;
import com.nit.exception.ResourceNotFoundException;
import com.nit.repository.CarRepository;
import com.nit.repository.ShowRoomRepository;
@Service
public class CarImplement implements CarService {
	@Autowired
	CarRepository cr;
	@Autowired
	ShowRoomRepository srr;
	public List<CarShowRoom> getall()
	{
		List<CarShowRoom> list=cr.findAll();
		return list;
	}
	public CarShowRoom add(CarShowRoom cs)
	{
		cr.save(cs);
		return cs;
	}
	public String update(int id,double price)
	{
		CarShowRoom c=cr.findById(id).orElseThrow(()->new ResourceNotFoundException("ID IS NOT FOUND TO UPDATE"));
		c.setPrice(price);
		cr.save(c);
		return "CAR DATA UPDATED SUCESSFULLLY";
	}
	public CarShowRoom addShowRoom(int carid,int showroomid)
	{
		ShowRoom sr=srr.findById(showroomid).orElseThrow(()->new ResourceNotFoundException("SHOWROOM ID NOT FOUND"));
		CarShowRoom csr=cr.findById(carid).orElseThrow(()->new ResourceNotFoundException("CAR ID NOT FOUND"));
		csr.setShowroom(sr);
		return cr.save(csr);
	}
	public String delete(int id)
	{
		if(!cr.existsById(id))
		{
			throw new ResourceNotFoundException("ID IS NOT FOUND TO DELETE");
		}
		cr.deleteById(id);
		return "CAR DETAILS DELETED BASED ON ID";
	}
	public List<CarShowRoom> byBrand(String brand)
	{
		List<CarShowRoom> list=cr.findByBrandIgnoreCase(brand);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("BRAND IS NOT FOUND");
		}
		return list;	
	}
	public CarShowRoom byModel(String model)
	{
		return cr.findByModelIgnoreCase(model);
	}
	public List<CarShowRoom> byPrice(double price)
	{
		List<CarShowRoom> list=cr.findByPrice(price);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("NO CARS FOUND ON THE PRICE");
		}
		return list;
	}
	public List<CarShowRoom> byBrandAndPrice(String brand,double price)
	{
		List<CarShowRoom> list=cr.findByBrandAndPrice(brand, price);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("NO CARS FOUND ON THE BRAND AND PRICE");
		}
		return list;
	}
	public List<CarShowRoom> byPriceBetween(double min,double max)
	{
		List<CarShowRoom> list=cr.findByPriceBetween(min, max);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("NO CARS FOUND ON THE PRICES");
		}
		return list;
	}
	public List<CarShowRoom> byBrandStartingWith(String brand)
	{
		List<CarShowRoom> list=cr.findByBrandStartingWithIgnoreCase(brand);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("NO CARS FOUND ON THE BRAND");
		}
		return list;
	}
	public List<CarShowRoom> byBrandContaining(String brand)
	{
		List<CarShowRoom> list=cr.findByBrandContainingIgnoreCase(brand);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("NO CARS FOUND ON THE BRAND");
		}
		return list;
	}
	public List<CarShowRoom> byBrandEndingWith(String brand)
	{
		List<CarShowRoom> list=cr.findByBrandEndingWithIgnoreCase(brand);
		if(list.isEmpty())
		{
			throw new ResourceNotFoundException("NO CARS FOUND ON THE BRAND");
		}
		return list;
	}
	public Page<CarShowRoom> getCars(int pageNo)
	{
		PageRequest page=PageRequest.of(pageNo, 3,Sort.by("price").descending());
		return  cr.findAll(page);
	}
	public List<CarShowRoom> sortByPriceAsc()
	{
		return cr.findAll(Sort.by("price"));
	}
	public List<CarShowRoom> sortByPriceDesc()
	{
		return cr.findAll(Sort.by("price").descending());
	}
	public List<CarShowRoom> sortByBrand()
	{
		return cr.findAll(Sort.by("brand"));
	}
	public List<CarShowRoom> sortByBrandAndPriceAsc()
	{
		return cr.findAll(Sort.by("brand").and(Sort.by("price")));
	}

}
