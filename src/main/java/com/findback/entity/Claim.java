package com.findback.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Claim {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Claimant name cannot be empty")
	private String claimantName;

	@NotBlank(message = "Contact details cannot be empty")
	private String contactDetails;

	@NotBlank(message = "Claim description cannot be empty")
	private String claimDescription;

	private String status = "PENDING";

	@ManyToOne
	private LostItem lostItem;

	public Claim() {
	}

	public Integer getId() {
		return id;
	}

	public String getClaimantName() {
		return claimantName;
	}

	public void setClaimantName(String claimantName) {
		this.claimantName = claimantName;
	}

	public String getContactDetails() {
		return contactDetails;
	}

	public void setContactDetails(String contactDetails) {
		this.contactDetails = contactDetails;
	}

	public String getClaimDescription() {
		return claimDescription;
	}

	public void setClaimDescription(String claimDescription) {
		this.claimDescription = claimDescription;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LostItem getLostItem() {
		return lostItem;
	}

	public void setLostItem(LostItem lostItem) {
	        this.lostItem = lostItem;
	    }
}

