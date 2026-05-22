package com.pup.taguig.app.model;

import jakarta.persistence.Column;

public class StudentM {
	
	private Long studId;

	private String firstName;
	
	private String lastName;
	
	private float midtermGrade;

	private float finalGrade;

	public Long getStudId() {
		return studId;
	}

	public void setStudId(Long studId) {
		this.studId = studId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public float getMidtermGrade() {
		return midtermGrade;
	}

	public void setMidtermGrade(float midtermGrade) {
		this.midtermGrade = midtermGrade;
	}

	public float getFinalGrade() {
		return finalGrade;
	}

	public void setFinalGrade(float finalGrade) {
		this.finalGrade = finalGrade;
	}
	
	
}
