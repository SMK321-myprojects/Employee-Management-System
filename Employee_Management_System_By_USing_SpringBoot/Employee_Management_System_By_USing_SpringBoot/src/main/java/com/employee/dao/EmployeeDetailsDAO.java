package com.employee.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Repository;

import com.employee.entity.EmployeeDetailsEntity;
import com.employee.repository.EmployeeRepository;


/* @Repository :-->  is used to specify the class is used to perform the CRUD operations by depending on the Repository and also
 * create the bean for DAO classes*/
@Repository
public class EmployeeDetailsDAO 
{
	@Autowired
	EmployeeRepository employeeRepository;
	
	public EmployeeDetailsEntity insertEmployeeDetails(EmployeeDetailsEntity employeeDetailsEntity)
	{
		/*Insertion(operation)
		 * save() :-> It is used for to insert the data into the table*/
		
		
		return employeeRepository.save(employeeDetailsEntity);
		//save :--> used for both insertion and updation but here used for insertion
	}
      
	
	public List<EmployeeDetailsEntity> selectAllEmployeeDetails()
	{
		return employeeRepository.findAll();
	}
	
	public boolean deleteEmployeeDetailsByUsingEmpID(int empID)
	{
		employeeRepository.deleteById(empID);
		return true;
	}
	
	
	public EmployeeDetailsEntity selectEmployeeDetailsByUsingEmpID(int empID)
	{
		/*Selection operation*/
		
		EmployeeDetailsEntity employeeDetailsEntity =employeeRepository.findById(empID).get();
		return employeeDetailsEntity;
		
	
//		EmployeeDetailsEntity employeeDetailsEntity=
//				employeeRepository.findById(empID).orElse(new EmployeeDetailsEntity());
		
	}
	
	public int updateEmployeeDetails(EmployeeDetailsEntity employeeDetailsEntity)
    {
   	      return employeeRepository.updateEmployeeDetails(employeeDetailsEntity.getEmployeeName(), employeeDetailsEntity.getEmployeeMailID(), employeeDetailsEntity.getEmployeeMN(), employeeDetailsEntity.getEmployeeAddress(), employeeDetailsEntity.getEmployeeSalary(), employeeDetailsEntity.getEmpID());
    }
	
	
	
	public List<EmployeeDetailsEntity> filterEmployeeDetailsByUsingEmployyeNameOrEmployeeGenderOrEmployeeMailIDOrEmployeeAddress(String searchData)
	{
		return employeeRepository.getByEmployeeNameOrEmployeeMailIDOrEmployeeGenderOrEmployeeAddress(searchData, searchData, searchData, searchData);
	}
	
	

}

//public boolean updateEmployeeDetailsByUsingEmpID(int empID)
//{
//	Optional<EmployeeDetailsEntity> opt=employeeRepository.findById(empID);
//	
//	if(opt.isPresent())
//	{
//		EmployeeDetailsEntity em= opt.get();
//		
//		return true;
//			
//	}
//	else
//	{
//		return false;
//	}
//	
//	
//}
