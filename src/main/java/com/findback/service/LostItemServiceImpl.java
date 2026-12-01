package com.findback.service;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.findback.entity.LostItem;
import com.findback.exception.ItemNotFoundException;
import com.findback.repository.LostItemRepository;

@Service
public class LostItemServiceImpl implements LostItemService{

	
	@Autowired
	private LostItemRepository lostItemRepository;
	
	
	@Override
	public LostItem createLostItem(LostItem item) {
		
		return lostItemRepository.save(item);
	}

	@Override
	public List<LostItem> getAllItems() {
		
		return lostItemRepository.findAll();
	}

	@Override
	public LostItem getItemById(Integer id) {
		
		return lostItemRepository.findById(id).orElseThrow(()->new ItemNotFoundException("Item not found with ID: "+id));
	}

	@Override
	public LostItem updateItem(Integer id, LostItem item) {
		
		LostItem existingItem=getItemById(id);
		
		existingItem.setItemName(item.getItemName());
		existingItem.setDescription(item.getDescription());
		existingItem.setLocation(item.getLocation());
		existingItem.setStatus(item.getStatus());
		return lostItemRepository.save(existingItem);
	}

	@Override
	public void deleteItem(Integer id) {
		LostItem existingitem=getItemById(id); 
		lostItemRepository.delete(existingitem);
		
	}
	
	

	
	@Override
	public List<LostItem> searchItemsByName(String itemName) {
		
		return lostItemRepository.findByItemNameContainingIgnoreCase(itemName);
	}

	@Override
	public List<LostItem> getItemsByStatus(String status) {
		
		return lostItemRepository.findByStatus(status);
	}

	@Override
	public List<LostItem> findMatchesForLostItem(Integer lostItemId) {
		
		LostItem lostItem=lostItemRepository.findById(lostItemId).orElseThrow(()->new ItemNotFoundException("Item not found with id: "+lostItemId));
		
		List<LostItem>foundItems=lostItemRepository.findByStatus("FOUND");
		
		List<LostItem>matchedFoundItems=new ArrayList<>();
		
		for(LostItem foundItem:foundItems) {
		if(lostItem.getStatus().equalsIgnoreCase("LOST") 
				&& foundItem.getStatus().equalsIgnoreCase("FOUND")) {
			if (lostItem.getItemName().equalsIgnoreCase(foundItem.getItemName())
			        && lostItem.getLocation().equalsIgnoreCase(foundItem.getLocation())) {

			    matchedFoundItems.add(foundItem);
			}
			
		}
		}
		 return matchedFoundItems;
		
	
	}

	@Override
	public LostItem updateItemStatus(Integer id, String status) {
		LostItem existingItem = getItemById(id);

	    if (!status.equalsIgnoreCase("LOST")
	            && !status.equalsIgnoreCase("FOUND")) {
	        throw new IllegalArgumentException(
	                "Invalid status. Status must be LOST or FOUND"
	        );
	    }

	    existingItem.setStatus(status.toUpperCase());

	    return lostItemRepository.save(existingItem);
	}

}
