package com.BookClub.Project.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookClub.Project.Userentity.Bookentity;

@Repository
public interface Repository1_class extends JpaRepository<Bookentity, Integer>{

	

	

}
