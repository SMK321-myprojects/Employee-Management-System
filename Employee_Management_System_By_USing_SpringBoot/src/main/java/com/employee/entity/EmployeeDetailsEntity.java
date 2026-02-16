package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name="Employee_Details")
public class EmployeeDetailsEntity
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int empID;
	@Column(nullable=false,name="Employee_Name")
    private String employeeName;
	@Column(nullable=false,unique=true,name="Employee_MailID")
	private String employeeMailID;
	@Column(nullable=false,unique=true,name="Employee_MobileNumber")
    private long employeeMN;
	@Column(nullable=false,name="Employee_Salary")
	private double employeeSalary;
	@Column(nullable=false,name="Employee_Deptno")
	private int deptno;
	@Column(nullable=false,name="Employee_Gender")
	private String employeeGender;
	@Column(nullable=false,name="Employee_Address")
	private String employeeAddress;
}
