package com.workshop.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

	private String studentName;
	private String department;
	private Course course;
	private Training training;
	
	// do not add default constructor
	// if i create a constructor with the dependency as parameter
	// it will be injected automatically
	// no need to add @Autowired annotation
	
	public Student(Course course, Training training) {
		super();
		this.course = course;
		this.training = training;
	}
	
	
	public String getStudentName() {
		return studentName;
	}
	
	@Value("Sri")
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getDepartment() {
		return department;
	}
	@Value("ECE")
	public void setDepartment(String department) {
		this.department = department;
	}
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}


	@Override
	public String toString() {
		return "Student [studentName=" + studentName + ", department=" + department + ", course=" + course
				+ ", training=" + training + "]";
	}
	
	
	
}
