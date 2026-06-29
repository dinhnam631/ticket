package com.dinhnam.tickets.controllers;

import com.dinhnam.tickets.domain.dto.ErrorDto;
import com.dinhnam.tickets.exceptions.*;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
        //xử lí lỗi xảy ra ngoại lệ ticket not found
    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTicketNotFoundException(
            TicketNotFoundException ex
    ){
         log.error("Caught TicketNotFoundException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("Ticket not found");
         return  new ResponseEntity<>(errorDto,HttpStatus.BAD_REQUEST);
    }
    //khi tickets soldout
    @ExceptionHandler(TicketsSoldOutException.class)
    public ResponseEntity<ErrorDto> handleTicketsSoldOutException(
            TicketsSoldOutException ex
    ){
         log.error("Caught TicketsSoldOutException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("Tickets are sold out for this ticket type");
         return  new ResponseEntity<>(errorDto,HttpStatus.BAD_REQUEST);
    }
    //khi qr code not found
    @ExceptionHandler(QrCodeNotFoundException.class)
    public ResponseEntity<ErrorDto> handleQrCodeNotFoundException(
            QrCodeNotFoundException ex
    ){
         log.error("Caught QrCodeNotFoundException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("QR Code not found");
         return  new ResponseEntity<>(errorDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    //khi qr code generation 
    @ExceptionHandler(QrCodeGenerationException.class)
    public ResponseEntity<ErrorDto> handleQrCodeGenerationException(
            QrCodeGenerationException ex
    ){
         log.error("Caught QrCodeGenerationException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("Unable to generate QR Code");
         return  new ResponseEntity<>(errorDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    //khi event update
    @ExceptionHandler(EventUpdateException.class)
    public ResponseEntity<ErrorDto> handleEventUpdateException(
            EventUpdateException ex
    ){
         log.error("Caught EventUpdateException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("Unable to update event");
         return  new ResponseEntity<>(errorDto,HttpStatus.BAD_REQUEST);
    }
    khi ticket type not found
    @ExceptionHandler(TicketTypeNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTicketTypeNotFoundException(
            TicketTypeNotFoundException ex
    ){
         log.error("Caught TicketTypeNotFoundException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("Ticket type not found");
         return  new ResponseEntity<>(errorDto,HttpStatus.BAD_REQUEST);
    }
    //khi event not found
    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorDto> handleEventNotFoundException(
            EventNotFoundException ex
    ){
         log.error("Caught EventNotFoundException", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("Event not found");
         return  new ResponseEntity<>(errorDto,HttpStatus.BAD_REQUEST);
    }
    //khi user not found
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> handleUserNotFoundException(
            UserNotFoundException ex
    ){
         log.error("Caught exception", ex);
         ErrorDto errorDto = new ErrorDto();
         errorDto.setError("User not found");
         return  new ResponseEntity<>(errorDto,HttpStatus.BAD_REQUEST);
    }

    //lỗi dữ liệu đầu vào
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> handleMethodArgumentNotValidException (
            MethodArgumentNotValidException ex
    ){
        log.error("Caught MethodArgumentNotValidException", ex);
        ErrorDto errorDto = new ErrorDto();

        BindingResult bindingResult = ex.getBindingResult();
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        String errorMessage = fieldErrors.stream()
                .findFirst()
                .map(fieldError -> fieldError.getField() + ": "+ fieldError.getDefaultMessage())
                .orElse("Validation error occurred");

        errorDto.setError(errorMessage);
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }
    //lỗi vi phạm ràng buộc
    @ExceptionHandler(ConstraintViolationException.class)
    public  ResponseEntity<ErrorDto> handlerConstraintViolationException(
            ConstraintViolationException ex
    ){
    log.error("Caught ConstraintViolationException",ex);
    ErrorDto errorDto = new ErrorDto();

    String errorMessage =   ex.getConstraintViolations()
            .stream()
            .findFirst()
            .map(violation->
                    violation.getPropertyPath() + ": " + violation.getMessage())
            .orElse("Constraint violation occurred");
    errorDto.setError(errorMessage);
    return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }
    //ngoại lệ khác chưa được @exceptionhandler khác xử lí
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto>  handlerException(Exception ex){
        log.error("Caught exception", ex);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("An unknown error occurred");
        return  new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
