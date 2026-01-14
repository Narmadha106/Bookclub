package com.BookClub.Project.Userentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name="meet_table")
public class Meetingentity {

	@Id
	@Column(name="meetId")
	private int meetId;
	@Column(name="meetDate")
	private int meetDate;
	@Column(name="meetTime")
	private int meetTime;
	public int getMeetId() {
		return meetId;
	}
	public void setMeetId(int meetId) {
		this.meetId = meetId;
	}
	public int getMeetDate() {
		return meetDate;
	}
	public void setMeetDate(int meetDate) {
		this.meetDate = meetDate;
	}
	public int getMeetTime() {
		return meetTime;
	}
	public void setMeetTime(int meetTime) {
		this.meetTime = meetTime;
	}
	public Meetingentity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
