package com.pup.taguig.app.service.impl;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.app.dto.DepartmentResponseDTO;
import com.pup.taguig.app.dto.StudentRequestDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;
import com.pup.taguig.app.repositoryM.StudentMapper;
import com.pup.taguig.app.service.StudentService;
import com.pup.taguig.app.model.StudentM;

@Service
public class StudentServiceImpl implements StudentService{

	private static final Logger LOGGER = LogManager.getLogger(StudentServiceImpl.class);
	
	@Autowired
	private StudentMapper studentMapper;
	
	@Override
	public StudentResponseDTO getUserById(Long studId) {
		LOGGER.info("Enter getUserById");
		StudentM student = studentMapper.findUserById(studId);
		LOGGER.info("End getUserById");
		
		return this.ToStudentResponseDTO(student);
	}

	@Override
	public List<StudentResponseDTO> retrieveAllStudents() {
		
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
		
		StudentM student = new StudentM();
		
		student.setFirstName(request.getFirstName());
		student.setLastName(request.getLastName());
		student.setMidtermGrade(request.getMidtermGrade());
		student.setFinalGrade(request.getFinalGrade());
		
		studentMapper.insertStudent(student);
		
		Long id = student.getStudId();
		
		return id;
	}

	@Override
	public boolean deleteStudentById(Long studId) {
		boolean result = false;
		
		try {
			if(studentMapper.findUserById(studId) != null) {
				studentMapper.deleteStudentById(studId);
				result = true;
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return result;
	}
	
	private StudentResponseDTO ToStudentResponseDTO(StudentM student) {
		if (student == null) {
			return null;
		}
		
		StudentResponseDTO responseDTO = new StudentResponseDTO(
				student.getStudId(),
				student.getFirstName(),
				student.getLastName(),
				student.getMidtermGrade(),
				student.getFinalGrade()
		);
		
		if (student.getDepartment() != null) {
			DepartmentResponseDTO deptDTO = new DepartmentResponseDTO();
			deptDTO.setId(student.getDepartment().getId());
			deptDTO.setName(student.getDepartment().getName());
			deptDTO.setDisplayName(student.getDepartment().getDisplayName());
		}
		return responseDTO;
	}

}