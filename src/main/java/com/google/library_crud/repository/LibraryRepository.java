package com.google.library_crud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.google.library_crud.dto.Library;


public interface LibraryRepository extends JpaRepository<Library, Integer>{

	public List<Library> findBybname(String bname);
	
	public List<Library> findByBnameAndBauthor(String bname,String bauthor);
}
