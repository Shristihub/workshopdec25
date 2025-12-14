package com.workshop.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component // class name in lowercase/ camelcase is your bean name
public class Employee {

	private String employeeName;
	private int employeeId;
	
	private Address address;
	
	public Address getAddress() {
		return address;
	}
	
//	@Autowired //address injected using setter method
	public void setAddress(Address address) {
		this.address = address;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	@Value("Priya")
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	@Value("10")
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	@Override
	public String toString() {
		return "Employee [employeeName=" + employeeName + ", employeeId=" + employeeId + ", address=" + address + "]";
	}
	
	
	
	
	
}
