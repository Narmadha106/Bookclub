package com.BookClub.Project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookClub.Project.Userentity.Meetingentity;



@Repository
public interface Repository2_class extends JpaRepository<Meetingentity, Integer>{

	

}
