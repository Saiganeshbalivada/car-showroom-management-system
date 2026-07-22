package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.CarShowRoom;
import com.nit.service.CarImplement;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(
	    name = "Car Management APIs",
	    description = "Perform operations on Cars"
	)
@RestController
@RequestMapping("/car")
public class CarController {
	@Autowired
	CarImplement cm;
	@Operation(
		    summary = "Get All Cars",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/all")
	public List<CarShowRoom> get()
	{
		return cm.getall();
	}
	@Operation(
		    summary = "Add the new Car",
		    description = "Adding new car to the database."
		)
	@PostMapping("/add")
	public CarShowRoom addData(@Valid @RequestBody CarShowRoom cs)
	{
		return cm.add(cs);
	}
	@Operation(
		    summary = "Update the Car price",
		    description = "Add new price to the Car."
		)
	@PutMapping("/update/{id}/{price}")
	public String update(@PathVariable int id,@Valid @PathVariable double price)
	{
		return cm.update(id,price);
	}
	@Operation(
		    summary = "Add Showroom to the Car",
		    description = "Assign the Showroom to Car."
		)
	@PutMapping("/addshowroomid/{carid}/{showroomid}")
	public CarShowRoom addshowroomId(@PathVariable int carid,@PathVariable int showroomid)
	{
		return cm.addShowRoom(carid, showroomid);
	}
	@Operation(
		    summary = "Delete the Car",
		    description = "Delete the Car from the database."
		)
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id)
	{
		return cm.delete(id);
	}
	@Operation(
		    summary = "Get The Cars based on the Brand",
		    description = "Get all the cars based on the brand from the database."
		)
	@GetMapping("/byBrand/{brand}")
	public List<CarShowRoom> brand(@Valid @PathVariable String brand)
	{
		return cm.byBrand(brand);
	}
	@Operation(
		    summary = "Get All Cars based on model",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byModel/{model}")
	public CarShowRoom model(@Valid @PathVariable String model)
	{
		return cm.byModel(model);
	}
	@Operation(
		    summary = "Get All Cars based on price",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byPrice/{price}")
	public List<CarShowRoom> price(double price)
	{
		return cm.byPrice(price);
	}
	@Operation(
		    summary = "Get All Cars based on brand and price",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byBrandAndPrice")
	public List<CarShowRoom> byBrandAndPrice(@Valid @RequestParam String brand,@RequestParam double price)
	{
		return cm.byBrandAndPrice(brand, price);
	}
	@Operation(
		    summary = "Get All Cars between the prices",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byPriceBetwee")
	public List<CarShowRoom> byPriceBetween(@RequestParam double min,@RequestParam double max)
	{
		return cm.byPriceBetween(min, max);
	}
	@Operation(
		    summary = "Get All Cars based on brand StartingWith",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byStarting/{brand}")
	public List<CarShowRoom> byBrandStartingWith(@Valid @PathVariable String brand)
	{
		return cm.byBrandStartingWith(brand);
	}
	@Operation(
		    summary = "Get All Cars based on brand ContainingWith",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byContaining/{brand}")
	public List<CarShowRoom> byBrandContaining(@Valid @PathVariable String brand)
	{
		return cm.byBrandContaining(brand);
	}
	@Operation(
		    summary = "Get All Cars based on brand EndingWith",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/byEnding/{brand}")
	public List<CarShowRoom> byBrandEndingWith(@Valid @PathVariable String brand)
	{
		return cm.byBrandEndingWith(brand);
	}
	@Operation(
		    summary = "Get All Cars based on PageN0",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("/page/{pageNo}")
	public Page<CarShowRoom> getCars(@PathVariable int pageNo)
	{
		return cm.getCars(pageNo);
	}
	@Operation(
		    summary = "Get All Cars based on price Asc",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("sortbyprice_asc")
	public List<CarShowRoom> sortByPriceAsc()
	{
		return cm.sortByPriceAsc();
	}
	@Operation(
		    summary = "Get All Cars based on price Desc",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("sortbyprice_desc")
	public List<CarShowRoom> sortByPriceDesc()
	{
		return cm.sortByPriceDesc();
	}
	@Operation(
		    summary = "Get All Cars based on sort by brand ",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("sortbybrand")
	public List<CarShowRoom> sortByBrand()
	{
		return cm.sortByBrand();
	}
	@Operation(
		    summary = "Get All Cars based on price and brand",
		    description = "Returns all available cars from the database."
		)
	@GetMapping("sortbybrandandprice")
	public List<CarShowRoom> sortByBrandAndPrice()
	{
		return cm.sortByBrandAndPriceAsc();
	}

}
