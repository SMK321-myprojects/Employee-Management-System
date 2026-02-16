
package com.employee.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDetailsDTO
{
	@NotNull(message="Employee name should not be null")
	@NotBlank(message="Employee name should not be blank")
	@Pattern(regexp="^[A-Za-z]+$",message="Name should not be contains Digits")
    private String employeeName;
	@Email(message="Invalid EmailID")
    private String employeeMailID;
	@NotNull(message="Employee mobile number should not be null")
	@Max(value=9999999999l,message="Invalid Mobile Number")
	@Min(value=6000000000l,message="Mobile number should starts with 6 or 7 or 8 or 9")
    private long employeeMN;
	@NotNull(message="Salary should not be null")
	@PositiveOrZero(message="Salary should be Zero or more than zero")
    private double employeeSalary;
	@PositiveOrZero(message="Deptno should be zero or more than zero")
    private int deptno;
	@NotNull(message="Employee Gender should not be null")
    private String employeeGender;
	@NotNull(message="Employee address should not be null")
    private String employeeAddress;
}
