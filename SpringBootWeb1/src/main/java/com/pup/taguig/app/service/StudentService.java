package com.pup.taguig.app.service;

import java.util.List;

import com.pup.taguig.app.dto.StudentRequestDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;

public interface StudentService {
	
	public StudentResponseDTO getUserById(Long studId);
	
	public List<StudentResponseDTO> retrieveAllStudents();
	
	public Long insertStudent(StudentRequestDTO request);
	
	public boolean deleteStudentById(Long studId);
}
