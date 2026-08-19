package com.google.library_crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.google.library_crud.dao.LibraryDao;
import com.google.library_crud.dto.Library;

@Service
public class LibraryService {
	
	@Autowired
	LibraryDao librarydao;
	
	public String insertData(Library library) {
		return librarydao.insertData(library);
	}
	
	public Library fetchByid(int id) {
		return librarydao.fetchByid(id);
	}
	
	public List<Library> fetchall(){
		return librarydao.fetchall();
	}

	public String deleteall() {
		return librarydao.deleteall();
	}
	
	public String deletebyid(int id) {
		return librarydao.deletebyid(id);
	}
	
	public Page<Library> fectchall(int page, int size){
		return librarydao.fetchall(page, size);
	}
	
	public List<Library> findbybname(String bname){
		return librarydao.findbybname(bname);
	}
	
	public List<Library> findBybnameAndbauthor(String bname, String bauthor){
		return librarydao.findBybnameAndbauthor(bname, bauthor);
	}

}
