package com.BookClub.Project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookClub.Project.Userentity.Notifyentity;


@Repository
public interface Repository3_class extends JpaRepository<Notifyentity, Integer>{

	

}
