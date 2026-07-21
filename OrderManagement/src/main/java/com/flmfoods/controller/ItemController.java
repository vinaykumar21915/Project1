package com.flmfoods.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.dto.AddItemRequestDTO;
import com.flmfoods.dto.ItemResponseDTO;
import com.flmfoods.dto.UpdateItemRequestDTO;
import com.flmfoods.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	ItemService itemService;
	
	@PostMapping("/add")
	public ItemResponseDTO addItem(@RequestBody AddItemRequestDTO addItemRequestDTO) {
		return itemService.addItem(addItemRequestDTO);
	}
	
	@GetMapping
	public List<ItemResponseDTO> getAllItems(){
		return itemService.getAllItems();
	}
	
	@GetMapping("/{id}")
	public ItemResponseDTO getItem(@PathVariable int id) {
		return itemService.getItemById(id);
	}
	
	@GetMapping("/byDiscount")
	public List<ItemResponseDTO> getItemsByDiscountGreaterThan(@RequestParam(required = false) Double discount){
		return itemService.getItemsByDiscount(discount);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteItem(@PathVariable int id) {
		return itemService.deleteItem(id);
	}
	
	@PutMapping("/update/{id}")
	public ItemResponseDTO updateItem(@PathVariable int id,@RequestBody UpdateItemRequestDTO updateRequestDTO) {
		return itemService.updateItem(id, updateRequestDTO);
	}
	
}
