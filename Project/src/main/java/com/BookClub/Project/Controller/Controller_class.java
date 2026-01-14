package com.BookClub.Project.Controller;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.BookClub.Project.Service.Service_class;
import com.BookClub.Project.Userentity.Userentity;

@RestController

public class Controller_class {

	@Autowired
	Service_class service;
	
	
        @GetMapping("/fetchuserdetails")
		public List<Userentity> fetchUserDetails(){
			return service.fetchUserDetails();
		
	}
		@PostMapping("/insertdata")
		public Userentity insertUserData(@RequestBody Userentity data){
		       return service.insertUserDetails(data);
				}
		@DeleteMapping("/deleterecordsbyid/{userId}")
		public String deletedata(@PathVariable int userId){
			return service.deleteData(userId);
		}
		@PutMapping("/updatedata/{userId}")
		public String updateExistingData(@PathVariable int userId,@RequestBody Userentity data){
			return service.updateData(userId, data);
				}
		@GetMapping("/pagination")
		public List<Userentity> fectchSortedRecords(@RequestParam int pageNo,@RequestParam int pageSize,@RequestParam String userName){
			return service.getPaginationRecord(pageNo,pageSize,userName);
		}
		@GetMapping("/startswith")
		public List<Userentity> fetchStartsWith(@RequestParam String userName){
		return service.fetchNames(userName);
	}
		@GetMapping("/endswith")
		public List<Userentity> fetchEndsWith(@RequestParam String userName){
		return service.fetchNames1(userName);
		}
		
		@GetMapping("/contains")
		public List<Userentity> ContainsWithName(@RequestParam String userName)
		{
			return service.fetchNamesContains(userName);
	}
		@GetMapping("/notcontains")
		public List<Userentity> notContainsWithName(@RequestParam String userName)
		{
			return service.fetchNamesNotContains(userName);
	}
		@GetMapping("/iscontaining")
		public boolean isContainingWithName(@RequestParam String userName)
		{
			return service.existsByIsContaining(userName);
	}
		@GetMapping("/notcontaining")
		public boolean notContainingWithName(@RequestParam String userName)
		{
			return service.existsByNotContaining(userName);
	}
		@PostMapping("/smtp")
		public String generateEmail(@RequestParam String receiver,@RequestParam String subject,@RequestParam String content) {
			return service.sendEmail(receiver,subject,content);
		}
		
}
