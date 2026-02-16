package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import com.employee.entity.EmployeeDetailsEntity;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<EmployeeDetailsEntity,Integer>//Integer(data type of primary key)
{

	
    //deleteBy , removeBy are the keywords to create the customized methods for deletion
	@Modifying  //select->delete/select->update
	@Transactional //auto-commit
	@Query("delete from EmployeeDetailsEntity emp where emp.empID=?1")//jpql query
	int deleteByEmpID(int empID);
	
	
	@Modifying
	@Transactional
	@Query("update EmployeeDetailsEntity emp set emp.employeeName=?1,emp.employeeMailID=?2,emp.employeeMN=?3, emp.employeeAddress=?4,emp.employeeSalary=?5 where emp.empID=?6")
	int updateEmployeeDetails(String name,String emailID,long mobnum,String address,double salary,int empID);	
	
	//search details by name or mail or gender or address
	 List<EmployeeDetailsEntity> getByEmployeeNameOrEmployeeMailIDOrEmployeeGenderOrEmployeeAddress(String name,String mailID,String gender,String address);
	
	
}
