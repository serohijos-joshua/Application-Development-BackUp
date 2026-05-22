package com.pup.taguig.app.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.app.dto.StudentRequestDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;
import com.pup.taguig.app.repository.StudentRepository;
import com.pup.taguig.app.repositoryM.StudentMapper;
import com.pup.taguig.app.service.UserService;
import com.pup.taguig.app.model.Student;
import com.pup.taguig.app.model.StudentM;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public Long addUser(StudentRequestDTO request) {
//		LocalDateTime date = LocalDateTime.now();
//		long studentID = 
//			date.getDayOfYear() +
//			date.getDayOfMonth() + 
//			date.getDayOfWeek().getValue() + 
//			date.getHour() + 
//			date.getMinute() +
//			date.getSecond() +
//			date.getNano();
//		student.setStudentID(studentID);
//		students.add(student);
		
		Student student = new Student(
				request.getFirstName(),
				request.getLastName(),
				request.getMidtermGrade(),
				request.getFinalGrade()
				); 
		student = studentRepository.save(student);
		
		return student.getStudId();    
	}

	@Override
	public List<StudentResponseDTO> retrieveAllStudents() {
		
		List<Student> students = studentRepository.findAll();
		
		List<StudentResponseDTO> response = new ArrayList<StudentResponseDTO>();
	
		for (Student student: students) {
			StudentResponseDTO dto = new StudentResponseDTO(
					student.getStudId(),
					student.getFirstName(),
					student.getLastName(),
					student.getMidtermGrade(),
					student.getFinalGrade()
					);
			response.add(dto);	
					
		}
		return response;
		
	}

	@Override
	public StudentResponseDTO getByUserId(Long studId) {
		
//		for (Student student : students) {
//			if (student.getStudentID().equals(StudentID)) {
//			return student;	
//			}
//		}  
		
		Student student = studentRepository.findById(studId)
				.orElseThrow(() -> new RuntimeException("User not found."));
		
		return new StudentResponseDTO(
				student.getStudId(),
				student.getFirstName(),
				student.getLastName(),
				student.getMidtermGrade(),
				student.getFinalGrade()
				);
	}

	@Override
	public List<StudentResponseDTO> searchByName(String name, String firstname) {
//		List<Student> result = new ArrayList<Student>();
//		for (Student student : students) {
//			if (name.equalsIgnoreCase(student.getLastName()) 
//					&& student.getFirstName().equalsIgnoreCase(firstname)) {
//				result.add(student);
//			}
//		}   
		
		List<Student> students = studentRepository.findByFirstNameAndLastName(firstname, name);
		
		return students.stream().map(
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
	public boolean deleteStudent(Long StudentID) {
//		for(Student student:students) {
//			if (student.getStudentID().equals(StudentID))	{
//				students.remove(student);
//				break;
//			}
//		}    
		
		if (studentRepository.existsById(StudentID)) {
			studentRepository.deleteById(StudentID);
			
			return true;
		}
		
		return false;
	}

}