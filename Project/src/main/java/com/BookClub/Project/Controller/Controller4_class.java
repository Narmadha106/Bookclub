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

import com.BookClub.Project.Service.Service4_class;
import com.BookClub.Project.Userentity.Discussionentity;





@RestController
public class Controller4_class {

	@Autowired
	Service4_class service;
	
	
		
		@GetMapping("/fetchdiscussdetails")
		public List<Discussionentity> fetchDiscussDetails(){
			return service.fetchDiscussDetails();
		
	}
		@PostMapping("/insertdiscussdata")
		public Discussionentity insertDiscussData(@RequestBody Discussionentity data){
		       return service.insertDiscussDetails(data);
				}
		@DeleteMapping("/deletediscussrecordsbyid/{discussId}")
		public String deletedata(@PathVariable int discussId){
			return service.deleteData(discussId);
		}
		@PutMapping("/updatediscussdata/{discussId}")
		public String updateExistingData(@PathVariable int discussId,@RequestBody Discussionentity data){
			return service.updateData(discussId, data);
				}


}
