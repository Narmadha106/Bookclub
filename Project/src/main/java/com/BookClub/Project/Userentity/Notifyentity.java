package com.BookClub.Project.Userentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="notify_table")
public class Notifyentity {

	@Id
	@Column(name="notifyId")
	private int notifyId;
	@Column(name="notifyMess")
	private String notifyMess;
	public int getNotifyId() {
		return notifyId;
	}
	public void setNotifyId(int notifyId) {
		this.notifyId = notifyId;
	}
	public String getNotifyMess() {
		return notifyMess;
	}
	public void setNotifyMess(String notifyMess) {
		this.notifyMess = notifyMess;
	}
	public Notifyentity() {
		super();
		// TODO Auto-generated constructor stub
	}

}
