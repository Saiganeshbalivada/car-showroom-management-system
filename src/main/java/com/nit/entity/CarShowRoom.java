package com.nit.entity;

import org.springframework.stereotype.Controller;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
@Entity
@Table (name = "carshowroom")
public class CarShowRoom {
	@Id
	@GeneratedValue
	private int carId;
	@NotBlank (message = "Empty space not allowed")
	private String brand;
	@NotBlank (message = "Empty space not allowed")
	private String model;
	@Positive
	private double price;
	@NotBlank(message = "Must enter the colour")
	private String colour;
	@Min(2020)
	@Max(2026)
	private int manufactureYear;
	public enum FuelType
	{
		PETROL,
	    DIESEL,
	    ELECTRIC,
	    CNG,
	    HYBRID
	}
	@Enumerated(EnumType.STRING)
	private FuelType fueltype;
	private boolean avaliable;
	@NotBlank(message ="must enter the registration number")
	private String registrationNumber;
	@ManyToOne
	@JoinColumn(name="showroom_id")
	@JsonBackReference
	private ShowRoom showroom;

}
