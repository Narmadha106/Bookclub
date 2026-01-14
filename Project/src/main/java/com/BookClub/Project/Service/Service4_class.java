package com.BookClub.Project.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BookClub.Project.Repository.Repository4_class;

import com.BookClub.Project.Userentity.Discussionentity;


@Service
public class Service4_class {

	@Autowired
	Repository4_class repo;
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
	
	public List<Discussionentity> fetchDiscussDetails(){
	     return repo.findAll();
	}
	public Discussionentity insertDiscussDetails(Discussionentity data){
		return repo.save(data);
	}
	
	public String deleteData(int discuss_id){
		if(repo.existsById(discuss_id)) {
			repo.deleteById(discuss_id);
			return "Data deleted successfully";
		}
		else
		{
			return discuss_id+"Data not found";
		}
		
	}
	public String updateData(int discussId,Discussionentity data){
		if(repo.existsById(discussId)) {
		repo.save(data);
		return discussId+"Data updated successfully";
		}
		else
		{
			return discussId+"Data not found";
		}
	}
	

}
