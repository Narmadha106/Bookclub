package com.BookClub.Project.Controller;





import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.BookClub.Project.Service.Service1_class;

import com.BookClub.Project.Userentity.Bookentity;


@RestController
public class Controller1_class {

	@Autowired
	Service1_class service;
	
	
		
		@GetMapping("/fetchbookdetails")
		public List<Bookentity> fetchBookDetails(){
			return service.fetchBookDetails();
		
	}
		@PostMapping("/insertbookdata")
		public Bookentity insertBookData(@RequestBody Bookentity data){
		       return service.insertBookDetails(data);
				}
		@DeleteMapping("/deletebookrecordsbyid/{bookId}")
		public String deletedata(@PathVariable int bookId){
			return service.deleteData(bookId);
		}
		@PutMapping("/updatebookdata/{bookId}")
		public String updateExistingData(@PathVariable int bookId,@RequestBody Bookentity data){
			return service.updateData(bookId, data);
				}

}
