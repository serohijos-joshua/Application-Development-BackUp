package com.pup.taguig.app.service;

import java.util.List;

import com.pup.taguig.app.dto.StudentRequestDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;

public interface UserService {
	
	public Long addUser(StudentRequestDTO student);
	
	public List<StudentResponseDTO> retrieveAllStudents();
	
	public StudentResponseDTO getByUserId(Long studId);
	
	public List<StudentResponseDTO> searchByName(String name, String firstName);
	
	public boolean deleteStudent(Long studId);
}
