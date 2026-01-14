package com.BookClub.Project.Service;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BookClub.Project.Repository.Repository1_class;
import com.BookClub.Project.Userentity.Bookentity;

@Service
public class Service1_class {

	@Autowired
	Repository1_class repo;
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
	
	public List<Bookentity> fetchBookDetails(){
	     return repo.findAll();
	}
	public Bookentity insertBookDetails(Bookentity data){
		return repo.save(data);
	}
	
	public String deleteData(int book_id){
		if(repo.existsById(book_id)) {
			repo.deleteById(book_id);
			return "Data deleted successfully";
		}
		else
		{
			return book_id+"Data not found";
		}
		
	}
	public String updateData(int bookId,Bookentity data){
		if(repo.existsById(bookId)) {
		repo.save(data);
		return bookId+"Data updated successfully";
		}
		else
		{
			return bookId+"Data not found";
		}
	}
}
