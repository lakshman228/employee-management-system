package com.example.employee_management_system.dto;

import java.math.BigDecimal;

import lombok.Data;

import jakarta.validation.constraints.*;



@Data
public class EmployeeRequest {


    @NotBlank(message = "First name is required")
    private String firstName;



    @NotBlank(message = "Last name is required")
    private String lastName;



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



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getDepartment() {
		return department;
	}



	public void setDepartment(String department) {
		this.department = department;
	}



	public BigDecimal getSalary() {
		return salary;
	}



	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}



	@NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;



    @NotBlank(message = "Department is required")
    private String department;



    @NotNull(message = "Salary is required")
    @DecimalMin(
        value = "0.0",
        message = "Salary cannot be negative"
    )
    private BigDecimal salary;

}