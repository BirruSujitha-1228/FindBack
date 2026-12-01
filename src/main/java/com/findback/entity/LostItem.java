package com.findback.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class LostItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message = "Item name cannot be empty")
	private String itemName;
	@NotBlank(message="Description cannot be empty")
	private String description;
	@NotBlank(message="Location cannot be empty")
	private String location;
	@NotBlank(message="Status cannot be empty")
	@Pattern(
			regexp="LOST|FOUND",
			message= "Status must be Lost or Found"
	)
	private String status;
	
	
	public LostItem() {
		super();
	}

	public LostItem(String itemName, String description, String location, String status) {
		super();
		this.itemName = itemName;
		this.description = description;
		this.location = location;
		this.status = status;
	}
	
	public Integer getId() {
		return id;
	}

	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
