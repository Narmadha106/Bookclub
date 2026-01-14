package com.BookClub.Project.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BookClub.Project.Repository.Repository2_class;
import com.BookClub.Project.Userentity.Meetingentity;



@Service
public class Service2_class {

	@Autowired
	Repository2_class repo;
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/user_details";
		String username="root";
		String password="root";
			
		try(Connection con = DriverManager.getConnection(url, username, password)){
			if(con!=null) {
				System.out.println("Connection established successfully");
			}
			else {
				System.out.println("Connection failed");
			}
		}catch(SQLException ex) {
			System.out.println("Failed to connect db"+ex.getMessage());
		}
	}
	
	public List<Meetingentity> fetchMeetDetails(){
	     return repo.findAll();
	}
	public Meetingentity insertMeetDetails(Meetingentity data){
		return repo.save(data);
	}
	
	public String deleteData(int meet_id){
		if(repo.existsById(meet_id)) {
			repo.deleteById(meet_id);
			return "Data deleted successfully";
		}
		else
		{
			return meet_id+"Data not found";
		}
		
	}
	public String updateData(int meetId,Meetingentity data){
		if(repo.existsById(meetId)) {
		repo.save(data);
		return meetId+"Data updated successfully";
		}
		else
		{
			return meetId+"Data not found";
		}
	}
	

}
