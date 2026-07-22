package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.ShowRoom;
import com.nit.service.ShowRoomImplement;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(
	    name = "Showroom Management APIs",
	    description = "Perform operations on Showroom"
	)
@RestController
@RequestMapping("/showroom")
public class ShowRoomController {
	@Autowired
	ShowRoomImplement sri;
	@Operation(
		    summary = "Add the new Showroom",
		    description = "Adding Showroom."
		)
	@PostMapping("/addshowroom")
	public ShowRoom addShowRoom(@Valid @RequestBody ShowRoom sr)
	{
		return sri.add(sr);
	}
	@Operation(
		    summary = "Get All Showrooms",
		    description = "Returns all available Showroom from the database."
		)
	@GetMapping("/all")
	public List<ShowRoom> get()
	{
		return sri.getAll();
	}
	@Operation(
		    summary = "Get the Showroom",
		    description = "Returns all available Showroom from the database."
		)
	@GetMapping("/getone/{id}")
	public ShowRoom getShowRoom(@PathVariable int id)
	{
		return sri.getOne(id);
	}
	@Operation(
		    summary = "Update the Showroom",
		    description = "Update the Showroom based on ID."
		)
	@PutMapping("/update/{id}/{name}")
	public String upadteShowRoom(@PathVariable int id,@Valid @PathVariable String name)
	{
		return sri.update(id, name);
	}
	@Operation(
		    summary = "Delete the Showroom",
		    description = "Delete Showroom based on ID."
		)
	@DeleteMapping("/delete/{id}")
	public String deleteShowRoom(@PathVariable int id)
	{
		return sri.delete(id);
	}

}
