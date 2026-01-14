package com.BookClub.Project.Repository;




import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookClub.Project.Userentity.Userentity;


@Repository
public interface Repository_class extends JpaRepository<Userentity, Integer> {
	public Page<Userentity> findAll(Pageable page);
	List<Userentity> findByUserNameStartsWith(String userName);

	List<Userentity> findByUserNameEndsWith(String userName);

	List<Userentity> findByUserNameContaining(String userName);

	List<Userentity> findByUserNameNotContaining(String userName);

	boolean existsByUserNameIsContaining(String userName);

	boolean existsByUserNameNotContaining(String userName);


	

}

