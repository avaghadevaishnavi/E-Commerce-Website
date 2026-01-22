package com.example.hello.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hello.entity.Section;
import com.example.hello.response.ResponseStructure;
import com.example.hello.service.SectionService;



@RestController
@RequestMapping("/api/sections")
public class SectionController {

    @Autowired
    private SectionService sectionService;

    // Save a new section
    @PostMapping
    public ResponseEntity<ResponseStructure<Section>> saveSection(@RequestBody Section section) {

        Section saved = sectionService.saveseaction(section);

        ResponseStructure<Section> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("Section saved successfully");
        response.setData(saved);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get section by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Section>> getSection(@PathVariable int id) {

        Section section = sectionService.getsectionById(id);

        ResponseStructure<Section> response = new ResponseStructure<>();

        if (section != null) {
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("Section retrieved successfully");
            response.setData(section);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatuscode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Section not found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Update section by ID
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Section>> updateSection(
            @PathVariable int id,
            @RequestBody Section section) {

        Section updated = sectionService.updatesection(id, section);

        ResponseStructure<Section> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Section updated successfully");
        response.setData(updated);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Delete section by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteSection(@PathVariable int id) {

        sectionService.deletesection(id);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("Section deleted successfully");
        response.setData("Section deleted");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get all sections
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Section>>> getAllSections() {

        List<Section> sections = sectionService.getallsection();

        ResponseStructure<List<Section>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("All sections fetched successfully");
        response.setData(sections);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}