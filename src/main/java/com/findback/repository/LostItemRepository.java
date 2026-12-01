package com.findback.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import com.findback.entity.LostItem;

public interface LostItemRepository extends JpaRepository<LostItem,Integer> {
           
	List<LostItem> findByItemNameContainingIgnoreCase(String itemName);
	
	List<LostItem> findByStatus(String status);
}
