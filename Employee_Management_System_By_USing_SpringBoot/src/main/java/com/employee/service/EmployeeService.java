package com.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDetailsDAO;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetailsEntity;



@Service
public class EmployeeService 
{
  //service is the layers helps for validation,calculation,create structure of the response
	@Autowired
	private EmployeeDetailsDAO employeeDetailsDAO;
  
  public void employeeRegistration(EmployeeDetailsDTO employeeDetailsDTO)
  {
	  EmployeeDetailsEntity employeeDetailsEntity = new EmployeeDetailsEntity();
	  
	  employeeDetailsEntity.setEmployeeName(employeeDetailsDTO.getEmployeeName());
	  employeeDetailsEntity.setEmployeeMailID(employeeDetailsDTO.getEmployeeMailID());
	  employeeDetailsEntity.setEmployeeSalary(employeeDetailsDTO.getEmployeeSalary());
	  employeeDetailsEntity.setEmployeeMN(employeeDetailsDTO.getEmployeeMN());
	  employeeDetailsEntity.setEmployeeGender(employeeDetailsDTO.getEmployeeGender());
	  employeeDetailsEntity.setDeptno(employeeDetailsDTO.getDeptno());
	  employeeDetailsEntity.setEmployeeAddress(employeeDetailsDTO.getEmployeeAddress());
	  
	  employeeDetailsDAO.insertEmployeeDetails(employeeDetailsEntity);
	  
  }
  
  
    public List<EmployeeDetailsEntity> getAllEmployeeDetails()
   {
	  List<EmployeeDetailsEntity> allEmployeeDetails=employeeDetailsDAO.selectAllEmployeeDetails();
	  if(allEmployeeDetails.isEmpty())
	  {
		  return null;
	  }
	  else {
		 return  allEmployeeDetails;
	 }
	 
  }
    
     public boolean deleteEmployeeDetailsByUsingEmpId(int empiD)
	 {
		return  employeeDetailsDAO.deleteEmployeeDetailsByUsingEmpID(empiD);
	 }
    
     public EmployeeDetailsEntity getEmployeeDetailsByUsingEmpId(int empID)
     {
    	
         return employeeDetailsDAO.selectEmployeeDetailsByUsingEmpID(empID);
         
         //if no object will found then it returns an exception call[no such value exception] and this can be handled in global exception handler
     }
     
     
     public int updateEmployeeDetails(EmployeeDetailsEntity employeeDetailsEntity)
     {
    	 return employeeDetailsDAO.updateEmployeeDetails(employeeDetailsEntity);
     }

     
     public List<EmployeeDetailsEntity> searchDetailsByUsingEmployeeNameOrEmployeeGenderOrEmployeeMailIDOrEmployeeAddress(String searchData)
     {
    	List<EmployeeDetailsEntity> list = employeeDetailsDAO.filterEmployeeDetailsByUsingEmployyeNameOrEmployeeGenderOrEmployeeMailIDOrEmployeeAddress(searchData);
    	
    	if(!list.isEmpty())
    	{
    		return list;
    	}
    	else
    	{
    		// throw a new exception class
    		return null;
    	}
     }
  
}
