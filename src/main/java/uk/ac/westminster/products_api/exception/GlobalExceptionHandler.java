package uk.ac.westminster.products_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ControllerAdvice;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(ProductNotFoundException ex){

        ErrorResponse body=new ErrorResponse(ex.getMessage(),404);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
