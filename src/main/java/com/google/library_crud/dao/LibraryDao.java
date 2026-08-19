package com.google.library_crud.dao;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.google.library_crud.dto.Library;
import com.google.library_crud.exception.ResourceNotFoundException;
import com.google.library_crud.repository.LibraryRepository;

@Repository
public class LibraryDao {
	
	@Autowired
	LibraryRepository libraryrepository;
	
	public String insertData(Library library) {
		libraryrepository.save(library);
		return "data inserted";
		
	}
	
	public Library fetchByid(int id) {
	return  libraryrepository.findById(id)
		.orElseThrow(()->
		new ResourceNotFoundException("Something went wrong"));
	}
	
	public List<Library> fetchall(){
		List<Library> l3=libraryrepository.findAll();
		return l3;
	}
	
	public String deleteall() {
		libraryrepository.deleteAll();
		return "data deleted";
		
	}
	
	public String deletebyid(int id) {
		libraryrepository.deleteById(id);
		return "data deleted";
	}

public Page<Library> fetchall(int page,int size){
	PageRequest p1=PageRequest.of(page, size, Sort.by("bauthor"));
	return libraryrepository.findAll(p1);
}

public List<Library> findbybname(String bname){
	return libraryrepository.findBybname(bname);
	
}

public List<Library> findBybnameAndbauthor(String bname,String bauthor){
	return libraryrepository.findByBnameAndBauthor(bname, bauthor);
}
}
