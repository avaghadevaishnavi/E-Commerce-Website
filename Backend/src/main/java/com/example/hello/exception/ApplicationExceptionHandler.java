package com.example.hello.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.hello.response.ResponseStructure;

public class ApplicationExceptionHandler {
	
	@ExceptionHandler(AdminNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerAdminNotFound(AdminNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("admin not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerCustomerNotFound(CustomerNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("customer not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerAddressNotFound(AddressNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("Address not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(DeliveryNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerDeliveryNotFound(DeliveryNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("delivery not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ItemsNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerItemsNotFound(ItemsNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("item not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerorderNotFound(OrderNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("order not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(OrderItemNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerorderitemNotFound(OrderItemNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("orderitem not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerPaymentNotFound(PaymentNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("payment not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(SectionNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>handlerSectionNotFound(SectionNotFoundException ex){
		ResponseStructure<String> structure = new ResponseStructure<>();
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setMessage(ex.getMessage());
		structure.setData("section not found");
		return new ResponseEntity<>(structure,HttpStatus.NOT_FOUND);
	}
	

}
