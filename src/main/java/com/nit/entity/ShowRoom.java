package com.nit.entity;

import java.util.List;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
@Component
@Entity
@Table(name="showroom")
public class ShowRoom {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int showroomId;
	@NotBlank(message="Must Enter The Name")
	private String showroomName;
	@NotBlank(message="Must Enter The Location")
	private String location;
	@NotBlank(message="Must Enter The Owner Name")
	private String ownerName;
	@OneToMany(mappedBy = "showroom",cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<CarShowRoom> cars;
	

}
