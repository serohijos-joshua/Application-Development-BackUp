package com.pup.taguig.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pup.taguig.app.model.Student;

import java.util.List;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
	
	List<Student> findByFirstNameAndLastName(String firstName, String name);

}
