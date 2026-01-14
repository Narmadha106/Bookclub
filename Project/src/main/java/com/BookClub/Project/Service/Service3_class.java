package com.BookClub.Project.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BookClub.Project.Repository.Repository3_class;

import com.BookClub.Project.Userentity.Notifyentity;


@Service
public class Service3_class {

	@Autowired
	Repository3_class repo;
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
	
	public List<Notifyentity> fetchNotifyDetails(){
	     return repo.findAll();
	}
	public Notifyentity insertNotifyDetails(Notifyentity data){
		return repo.save(data);
	}
	
	public String deleteData(int notify_id){
		if(repo.existsById(notify_id)) {
			repo.deleteById(notify_id);
			return "Data deleted successfully";
		}
		else
		{
			return notify_id+"Data not found";
		}
		
	}
	public String updateData(int notifyId,Notifyentity data){
		if(repo.existsById(notifyId)) {
		repo.save(data);
		return notifyId+"Data updated successfully";
		}
		else
		{
			return notifyId+"Data not found";
		}
	}
	

}
