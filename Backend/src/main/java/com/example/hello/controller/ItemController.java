package com.example.hello.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Items;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.ItemService;



@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemsService;

    // Save a new item
    @PostMapping
    public ResponseEntity<ResponseStructure<Items>> saveItem(@RequestBody Items item) {
        Items saved = itemsService.saveItems(item);

        ResponseStructure<Items> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Item saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get item by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Items>> getItem(@PathVariable int id) {
        Items item = itemsService.getItemById(id);

        ResponseStructure<Items> response = new ResponseStructure<>();

        if (item != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Item retrieved successfully");
            response.setData(item);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Item not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Update item by ID
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Items>> updateItem(@PathVariable int id, @RequestBody Items item) {
        Items updated = itemsService.updateItem(id, item);

        ResponseStructure<Items> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Item updated successfully");
        response.setData(updated);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Delete item by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteItem(@PathVariable int id) {
        itemsService.deleteItem(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Item deleted successfully");
        response.setData("Item deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get all items
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Items>>> getAllItems() {
        List<Items> items = itemsService.getAllitems();

        ResponseStructure<List<Items>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All items fetched successfully");
        response.setData(items);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
