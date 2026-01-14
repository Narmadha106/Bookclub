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

import com.BookClub.Project.Service.Service3_class;
import com.BookClub.Project.Userentity.Notifyentity;


@RestController
public class Controller3_class {

	@Autowired
	Service3_class service;
	
	
		
		@GetMapping("/fetchnotifydetails")
		public List<Notifyentity> fetchNotifyDetails(){
			return service.fetchNotifyDetails();
		
	}
		@PostMapping("/insertnotifydata")
		public Notifyentity insertNotifyData(@RequestBody Notifyentity data){
		       return service.insertNotifyDetails(data);
				}
		@DeleteMapping("/deletenotifyrecordsbyid/{notifyId}")
		public String deletedata(@PathVariable int notifyId){
			return service.deleteData(notifyId);
		}
		@PutMapping("/updatenotifydata/{notifyId}")
		public String updateExistingData(@PathVariable int notifyId,@RequestBody Notifyentity data){
			return service.updateData(notifyId, data);
				}

}
