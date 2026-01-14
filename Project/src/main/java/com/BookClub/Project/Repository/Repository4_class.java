package com.BookClub.Project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookClub.Project.Userentity.Discussionentity;


@Repository
public interface Repository4_class  extends JpaRepository<Discussionentity, Integer>{

	
}
