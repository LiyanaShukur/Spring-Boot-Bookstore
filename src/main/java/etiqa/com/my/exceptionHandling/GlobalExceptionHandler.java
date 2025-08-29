package etiqa.com.my.exceptionHandling;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import java.util.NoSuchElementException;


import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
	 @ExceptionHandler(NoSuchElementException.class)
	    public ResponseEntity<?> handleNotFoundException(NoSuchElementException ex, WebRequest request) {
	        System.err.println("Resource not found: " + ex.getMessage());
	        Map<String, Object> errorDetails = new HashMap<>();
	        errorDetails.put("timestamp", new Date());
	        errorDetails.put("message", ex.getMessage());
	        errorDetails.put("details", request.getDescription(false));
	        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
	    }
	    
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<?> handleGlobalException(Exception ex, WebRequest request) {
	        System.err.println("Unexpected error: " + ex.getMessage());
	        Map<String, Object> errorDetails = new HashMap<>();
	        errorDetails.put("timestamp", new Date());
	        errorDetails.put("message", "An unexpected error occurred");
	        errorDetails.put("details", request.getDescription(false));
	        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	    
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<?> handleValidationException(MethodArgumentNotValidException ex, WebRequest request) {
	        System.err.println("Validation error: " + ex.getMessage());
	        Map<String, String> errors = new HashMap<>();
	        ex.getBindingResult().getAllErrors().forEach(error -> {
	            String fieldName = ((FieldError) error).getField();
	            String message = error.getDefaultMessage();
	            errors.put(fieldName, message);
	        });
	        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	    }
}
