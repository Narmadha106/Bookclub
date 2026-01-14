package com.BookClub.Project.Userentity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="user_table")
public class Userentity {

	@Id
	@Column(name="userId")
	private int userId;
	@Column(name="userName")
	private String userName;
	@Column(name="userEmail")
	private String userEmail;
	@Column(name="userPassword")
	private String userPassword;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	public Userentity() {
		super();
		// TODO Auto-generated constructor stub
	}
	@OneToOne
	@JoinColumn(name="Meetentity")
	private Meetingentity meet;
	public Meetingentity getMeet() {
		return meet;
	}
	public void setMeet(Meetingentity meet) {
		this.meet = meet;
	}
	public List<Bookentity> getEntity() {
		return entity;
	}
	public void setEntity(List<Bookentity> entity) {
		this.entity = entity;
	}
	@OneToMany(mappedBy="user" , cascade = CascadeType.ALL)
	private List<Bookentity> entity;	
}
