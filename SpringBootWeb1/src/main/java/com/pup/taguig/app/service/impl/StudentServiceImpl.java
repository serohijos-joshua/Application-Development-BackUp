package com.pup.taguig.app.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.app.dto.StudentRequestDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;
import com.pup.taguig.app.repositoryM.StudentMapper;
import com.pup.taguig.app.service.StudentService;
import com.pup.taguig.app.model.StudentM;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentMapper studentMapper;
	
	@Override
	public StudentResponseDTO getUserById(Long studId) {
		// TODO Auto-generated method stub
		StudentM student = studentMapper.findUserById(studId);
			
		return new StudentResponseDTO(
			student.getStudId(),
			student.getFirstName(),
			student.getLastName(),
			student.getMidtermGrade(),
			student.getFinalGrade()
			);
	}

	@Override
	public List<StudentResponseDTO> retrieveAllStudents() {
		// TODO Auto-generated method stub
		return studentMapper
				.retrieveAllStudents()
				.stream()
				.map(
				student->new StudentResponseDTO(
						student.getStudId(),
						student.getFirstName(),
						student.getLastName(),
						student.getMidtermGrade(),
						student.getFinalGrade()
						)
				).toList();
	}

	@Override
	public Long insertStudent(StudentRequestDTO request) {
		// TODO Auto-generated method stub
		StudentM student = new StudentM();
		
		student.setFirstName(request.getFirstName());
		student.setLastName(request.getLastName());
		student.setMidtermGrade(request.getMidtermGrade());
		student.setFinalGrade(request.getFinalGrade());
		
		studentMapper.insertStudent(student);
		
		Long id = student.getStudId();
		
		return id;
	}

}