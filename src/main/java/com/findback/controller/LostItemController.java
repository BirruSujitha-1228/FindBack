package com.findback.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.findback.entity.LostItem;
import com.findback.service.LostItemService;

import jakarta.validation.Valid;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class LostItemController {
	private final LostItemService lostItemService;

	public LostItemController(LostItemService lostItemService) {
		this.lostItemService = lostItemService;
	}

	// http://localhost:1228/items
	@PostMapping("/items")
	public LostItem createLostItem(@Valid @RequestBody LostItem item) {
		return lostItemService.createLostItem(item);

	}

	@GetMapping("/items")
	public List<LostItem> getAllItems() {
		return lostItemService.getAllItems();
	}

	@GetMapping("/items/{id}")
	public LostItem getbyId(@PathVariable Integer id) {
		return lostItemService.getItemById(id);

	}
	
	@PutMapping("/items/{id}")
	public LostItem updateItem(@PathVariable Integer id, @Valid@RequestBody LostItem item) {
		return lostItemService.updateItem(id,item);
	}
	
	@PatchMapping("/items/{id}/status")
	public LostItem updateItemStatus(
	        @PathVariable Integer id,
	        @RequestBody Map<String, String> request) {

	    String status = request.get("status");

	    return lostItemService.updateItemStatus(id, status);
	}
	
	@DeleteMapping("/items/{id}")
	public String deleteItem(@PathVariable Integer id) {
		lostItemService.deleteItem(id);
		return "Item deleted Succesfully";
	}
	
	@GetMapping("/items/search")
	public List<LostItem>searchItemsByName(@RequestParam String itemName){
		return lostItemService.searchItemsByName(itemName);
	}
	
	@GetMapping("/items/status/{status}")
	public List<LostItem>getItemsByStatus(@PathVariable String status){
		return lostItemService.getItemsByStatus(status);
		
	}
	
	@GetMapping("/items/{lostItemId}/matches")
	public List<LostItem> findMatchesForLostItem(
	        @PathVariable Integer lostItemId) {

	    return lostItemService.findMatchesForLostItem(lostItemId);
	}
	
	

}
