package com.example.itemapi.controller;

	import com.example.itemapi.model.Item;
	import jakarta.validation.Valid;
	import org.springframework.web.bind.annotation.*;

	import java.util.ArrayList;
	import java.util.List;

	@RestController
	@RequestMapping("/items")
	public class ItemController {

	    private List<Item> itemList = new ArrayList<>();

	    // Add new item
	    @PostMapping
	    public String addItem(@Valid @RequestBody Item item) {
	        itemList.add(item);
	        return "Item added successfully";
	    }

	    // Get item by id
	    @GetMapping("/{id}")
	    public Item getItemById(@PathVariable int id) {
	        for (Item item : itemList) {
	            if (item.getId() == id) {
	                return item;
	            }
	        }
	        return null;
	    }
	}



