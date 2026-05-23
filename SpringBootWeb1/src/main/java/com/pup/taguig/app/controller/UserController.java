package com.pup.taguig.app.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pup.taguig.app.dto.StudentRequestDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;
import com.pup.taguig.app.service.StudentService;
import com.pup.taguig.app.service.UserService;

@RestController
@RequestMapping("user")
public class UserController {
	
	private List<StudentResponseDTO> students = null;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private StudentService studentService;
	
//	@PostConstruct
//	public void init() {
//	
//		students = new ArrayList<StudentResponseDTO>();
//		
//		Student st1 = new Student((long) 1,"Dann Kyle", "Jundam", 87, 92);
//		Student st2 = new Student((long) 2,"Jermaine", "Agulto", 89, 94);
//		Student st3 = new Student((long) 3,"Frankie", "Espinola", 86, 94);
//		Student st4 = new Student((long) 4,"John", "Bautista", 74, 73);
//		Student st5 = new Student((long) 5,"Josh", "Serohijos", 78, 71);
//		
//		students.add(st1);
//		students.add(st2);
//		students.add(st3);
//		students.add(st4);
//		students.add(st5);
//			
//	}
	
	@GetMapping("/")
	public List<StudentResponseDTO> getAllUsers() {
		
		return userService.retrieveAllStudents();
	}
	
	@GetMapping("/{studId}")
	public StudentResponseDTO getUserById(@PathVariable Long studId) {
		
		if (Objects.nonNull(studId)) {
//			return userService.getByUserId(studId);
			return studentService.getUserById(studId);
		}		
		return null;
	}
	
	@PostMapping("/")
	public Long addStudent(@RequestBody StudentRequestDTO student) {
		
		Long result = null;
		
		if (Objects.nonNull(student)) {
			result = studentService.insertStudent(student);
		}
		return result;
		
	}
	
	@GetMapping("/filter")
	public List<StudentResponseDTO> searchByName(@RequestParam("lastName") String name, 
			@RequestParam String firstName) {
		
		List<StudentResponseDTO> result = new ArrayList<StudentResponseDTO>();
		if (Objects.nonNull(name) && Objects.nonNull(firstName)) {
			result = userService.searchByName(name, firstName);
		}
		return result;
	}
	
	@DeleteMapping("/{studId}")
	public boolean deleteStudent(@PathVariable Long studId) {
		return studentService.deleteStudentById(studId);
	}
	
}