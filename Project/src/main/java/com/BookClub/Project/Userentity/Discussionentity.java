package com.BookClub.Project.Userentity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


import jakarta.persistence.Table;

@Entity
@Table(name="discuss_table")
public class Discussionentity {

	@Id
	@Column(name="discussId")
	private int discussId;
	@Column(name="discussMessage")
	private String discussMessage;
	public int getDiscussId() {
		return discussId;
	}
	public void setDiscussId(int discussId) {
		this.discussId = discussId;
	}
	public String getDiscussMessage() {
		return discussMessage;
	}
	public void setDiscussMessage(String discussMessage) {
		this.discussMessage = discussMessage;
	}
	public Discussionentity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
