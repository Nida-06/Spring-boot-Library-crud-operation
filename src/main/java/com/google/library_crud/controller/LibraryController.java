package com.google.library_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.library_crud.dto.Library;
import com.google.library_crud.service.LibraryService;

@RestController
@RequestMapping("/lib")
public class LibraryController {
	
	@Autowired
	LibraryService libraryservice;
	
	@PostMapping
	public String insertData(@RequestBody Library library) {
		return libraryservice.insertData(library);
	}
	
	@GetMapping("/{id}")
	public Library fetchByid(@PathVariable int id) {
		return libraryservice.fetchByid(id);
	}
	
	@GetMapping
	public List<Library> fetchall(@RequestBody Library library){
		return libraryservice.fetchall();
	}
	
	@DeleteMapping
	public String deleteall(@RequestBody Library library) {
		return libraryservice.deleteall();
	}
	
	@DeleteMapping("/del")
	public String deletebyid(@RequestBody Library library) {
		int id=library.getId();
		return libraryservice.deletebyid(id);
	}
	
	@GetMapping("/fetall/{page}/{size}")
	public Page<Library> fetchall(@PathVariable int page,@PathVariable int size){
		return libraryservice.fectchall(page, size);
	}
	
	@GetMapping("/name/{bname}")
	public List<Library> findbybname(@PathVariable String bname){
		return libraryservice.findbybname(bname);
	}
	
	@GetMapping("/{bname}/{bauthor}")
	public List<Library> findBybnameAndbauthor(@PathVariable String bname, @PathVariable String bauthor){
		return libraryservice.findBybnameAndbauthor(bname, bauthor);
	}

}
