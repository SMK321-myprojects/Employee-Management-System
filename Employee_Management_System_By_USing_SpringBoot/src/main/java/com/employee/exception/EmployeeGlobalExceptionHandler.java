package com.employee.exception;

import java.util.HashMap;

import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class EmployeeGlobalExceptionHandler
{
//   @ResponseBody
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public String methodArgumentNotValidException(MethodArgumentNotValidException invalidException,Model model)
   {
	   Map<String,String> map= new HashMap();
	   invalidException.getBindingResult().getFieldErrors().forEach(error->{
			  map.put(error.getField(), error.getDefaultMessage());
	   });
	   model.addAttribute("invalidmsg", map);
//	   return "redirect:/registrationPage";
	    return "forward:/registrationPage";
	    
	/*redirect:-->It is used to change the direction of request from one API to another API.
	 * forward:-->It is used to send the value as a request and change the direction of the request from one API to another API*/
   }
   
   
   @ResponseBody
   @ExceptionHandler(NoSuchElementException.class)
   public String noSuchElementExceptionHandler()
   {
	   return "No Data Found";
   }
}

