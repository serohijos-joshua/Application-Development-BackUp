package com.pup.taguig.app.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.app.dto.DepartmentRequestDTO;
import com.pup.taguig.app.dto.DepartmentResponseDTO;
import com.pup.taguig.app.dto.StudentResponseDTO;
import com.pup.taguig.app.model.Department;
import com.pup.taguig.app.model.StudentM;
import com.pup.taguig.app.repository.DepartmentMapper;

import com.pup.taguig.app.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService{
	
	@Autowired
	private DepartmentMapper departmentRepository;

	@Override
	public DepartmentResponseDTO getDepartmentAndStudentsById(Long id) {
		
	DepartmentResponseDTO result = new DepartmentResponseDTO();
		
	try {
		Department department = departmentRepository.getDepartmentAndStudentsById(id);
		result.setId(department.getId());
		result.setName(department.getName());
		result.setDisplayName(department.getDisplayName());
		
		if(Objects.nonNull(department.getStudents())) {
			
			List<StudentResponseDTO> studDTOList = new ArrayList<StudentResponseDTO>();
			
			for(StudentM student : department.getStudents()) {
				StudentResponseDTO studResp = new StudentResponseDTO();
				studResp.setFirstName(student.getFirstName());
				studResp.setLastName(student.getLastName());
			
			studDTOList.add(studResp);
			}
			result.setStudents(studDTOList);
			
		}
		
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return result;
	}
}