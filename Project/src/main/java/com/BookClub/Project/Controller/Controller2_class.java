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

import com.BookClub.Project.Service.Service2_class;
import com.BookClub.Project.Userentity.Meetingentity;


@RestController
public class Controller2_class {

	@Autowired
	Service2_class service;
	
	
		
		@GetMapping("/fetchmeetdetails")
		public List<Meetingentity> fetchMeetDetails(){
			return service.fetchMeetDetails();
		
	}
		@PostMapping("/insertmeetdata")
		public Meetingentity insertMeetData(@RequestBody Meetingentity data){
		       return service.insertMeetDetails(data);
				}
		@DeleteMapping("/deletemeetrecordsbyid/{meetId}")
		public String deletedata(@PathVariable int meetId){
			return service.deleteData(meetId);
		}
		@PutMapping("/updatemeetdata/{meetId}")
		public String updateExistingData(@PathVariable int meetId,@RequestBody Meetingentity data){
			return service.updateData(meetId, data);
				}
}
