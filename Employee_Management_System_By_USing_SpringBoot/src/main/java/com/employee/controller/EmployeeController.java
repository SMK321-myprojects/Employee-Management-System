package com.employee.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.employee.EmployeeManagementSystemByUSingSpringBootApplication;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetailsEntity;
import com.employee.exception.EmployeeGlobalExceptionHandler;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;


@Controller
public class EmployeeController
{

    private final EmployeeRepository employeeRepository;

    private final EmployeeManagementSystemByUSingSpringBootApplication employeeManagementSystemByUSingSpringBootApplication;

    private final EmployeeGlobalExceptionHandler employeeGlobalExceptionHandler;
 
	@Autowired
	private EmployeeService employeeService;

    public EmployeeController(EmployeeGlobalExceptionHandler employeeGlobalExceptionHandler, EmployeeManagementSystemByUSingSpringBootApplication employeeManagementSystemByUSingSpringBootApplication, EmployeeRepository employeeRepository) {
        this.employeeGlobalExceptionHandler = employeeGlobalExceptionHandler;
        this.employeeManagementSystemByUSingSpringBootApplication = employeeManagementSystemByUSingSpringBootApplication;
        this.employeeRepository = employeeRepository;
    }
   

  
  @RequestMapping("/registrationPage")
  public String employeeRegistrationPage(Model model)
  {
	  
	  System.out.println("Employee Registration Page Called");
	  
	  model.addAttribute("employeeDetails",new EmployeeDetailsDTO());
	  /*we used model bcz here we need to print the data on the EmployeeRegistrationPage not on default browser*
	   * Model interface helps to transfer the object from controller to view
	   *employeeDetails is the reference and we have to use in  EmployeeRegistrationPage.html to refer the object <form action="/registration" th:object="${employeeDetails}">*/
	  
	  return "EmployeeRegistrationPage.html";
  }
  
 
  @RequestMapping("/registration")
  public String employeeRegistration( @Valid EmployeeDetailsDTO empDetailsDTO)
  {
	  employeeService.employeeRegistration(empDetailsDTO);
	  System.out.println("Registration Successful");
	  
	  
	  return "redirect:/getAllEmployeeDetails";
  }
  
  @RequestMapping("/getAllEmployeeDetails")
  public String getAllDetailsOfEmployee(Model model)
  {
	  List<EmployeeDetailsEntity> allEmployeeDetailsEntity=employeeService.getAllEmployeeDetails();
	  System.out.println(allEmployeeDetailsEntity);//print on the console to see whether the details/useful information of the object instead of printing its fully qualified name
	  
	  model.addAttribute("ListOfallEmployeeDetails",allEmployeeDetailsEntity);
	  
	  return "DisplayAllEmployeeDetails";
  }
  
  @RequestMapping("/deleteByID")
  public String deleteEmployeeDetailByID(int empID)
  {
	 System.out.println("Employee ID :-->"+ empID);
	 
	 employeeService.deleteEmployeeDetailsByUsingEmpId(empID);
	 
	 return "redirect:/getAllEmployeeDetails";
	 /*return "DisplayAllEmployeeDetails";  we are not using we have to provide the list of employee details to the form which is present in the page instead of that
	  * if we use this redirect:/getAllEmployeeDetails , this api will call this getAllDetailsOfEmployee(Model model) method to get the all details in the table and then returns DisplayAllEmployeeDetails.html page  */
	 
  }
  
  @RequestMapping("/updateByID")
  public String getEmployeeDetailsById(int empID,Model model)
  {
	  System.out.println("Employee Number : -->"+empID);
	  EmployeeDetailsEntity employeeDetailsEntity =
			  employeeService.getEmployeeDetailsByUsingEmpId(empID);
	  System.out.println(employeeDetailsEntity);
	  
	  model.addAttribute("employeeDetailsEntity",employeeDetailsEntity);
	  return "UpdateEmployeeDetails";
	  
	  
  }
  
  @RequestMapping("/updateEmployeeDetails")
  public String updateEmployeeDetails(EmployeeDetailsEntity employeeDetailsEntity)
  {
	  System.out.println(employeeDetailsEntity);
	  
	  int details=employeeService.updateEmployeeDetails(employeeDetailsEntity);
	  
	  return "redirect:/getAllEmployeeDetails";
  }
  
  @RequestMapping("/filterBy")
  public String searchDetailsByUsingNameOrMailOrGenderOrAddreess(String filterData,Model model)
  {
	  System.out.println("User searching for : "+filterData);
	  List<EmployeeDetailsEntity> searchDetails=employeeService.searchDetailsByUsingEmployeeNameOrEmployeeGenderOrEmployeeMailIDOrEmployeeAddress(filterData);
	    
	  model.addAttribute("ListOfallEmployeeDetails",searchDetails);
	  
	  return "DisplayAllEmployeeDetails";
  }
}
