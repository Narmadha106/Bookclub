package com.BookClub.Project.Service;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.BookClub.Project.Repository.Repository_class;

import com.BookClub.Project.Repository.smtprepo_class;


import com.BookClub.Project.Userentity.Userentity;
import com.first.Springboot.Employeeentity.smtpEntity;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;





@Service
public class Service_class {
	@Autowired
	Repository_class repo;
	
	@Autowired
	JavaMailSender sender;
	
	@Autowired
	smtprepo_class smtpRepo;
	
	
	
	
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
	
	public List<Userentity> fetchUserDetails(){
	     return repo.findAll();
	}
	public Userentity insertUserDetails(Userentity data){
		return repo.save(data);
	}
	
	public String deleteData(int user_id){
		if(repo.existsById(user_id)) {
			repo.deleteById(user_id);
			return "Data deleted successfully";
		}
		else
		{
			return user_id+"Data not found";
		}
		
	}
	public String updateData(int userId,Userentity data){
		if(repo.existsById(userId)) {
		repo.save(data);
		return userId+"Data updated successfully";
		}
		else
		{
			return userId+"Data not found";
		}
	}

	public List<Userentity> getPaginationRecord(int pageNo, int pageSize, String userName) {
		Pageable page = PageRequest.of(pageNo, pageSize, Sort.by(userName).ascending());
		
		
		return repo.findAll(page).getContent();
	}

	public List<Userentity> fetchNames(String userName) {
		return repo.findByUserNameStartsWith(userName);
	
	}

	public List<Userentity> fetchNames1(String userName) {
		return repo.findByUserNameEndsWith(userName);
	}
	

	public List<Userentity> fetchNamesContains(String userName) {
		
		return repo.findByUserNameContaining(userName);
	}

	public List<Userentity> fetchNamesNotContains(String userName) {
		return repo.findByUserNameNotContaining(userName);
	}

	public boolean existsByIsContaining(String userName) {
		return repo.existsByUserNameIsContaining(userName);
	}

	public boolean existsByNotContaining(String userName) {
		return repo.existsByUserNameNotContaining(userName);
	}

	public String sendEmail(String receiver, String subject, String content) {
		try {
			//to send mail
			MimeMessage msg=sender.createMimeMessage();
			MimeMessageHelper msgHelper=new MimeMessageHelper(msg);
			msgHelper.setTo(receiver);
			msgHelper.setSubject(subject);
			msgHelper.setText(content);
			sender.send(msg);
			
			//to save sent data in database
			smtpEntity smtp=new smtpEntity();
			smtp.setReceiver(receiver);
			smtp.setSubject(subject);
			smtp.setContent(content);
			
			
			return "Mail sent successfully";
			
			}
	
		catch(MessagingException e) {
			
			return "Mail not sent"+e.getMessage();
		}
	}

	
}
	

