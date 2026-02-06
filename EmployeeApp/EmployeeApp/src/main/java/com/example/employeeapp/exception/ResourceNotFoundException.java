package com.example.employeeapp.exception;

public class ResourceNotFoundException extends RuntimeException{
 /**
	 * 
	 */
	private static final long serialVersionUID = 8239093190111679592L;

 public ResourceNotFoundException(String message) {
	 super(message);
 }
}
