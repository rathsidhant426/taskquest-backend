package com.sidhant.TaskQuest20.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<String> handleTaskNotFoundException(TaskNotFoundException e){
        return new ResponseEntity<>("Error" + e.getMessage() , HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(TaskAlreadyCompletedException.class)
    public ResponseEntity<String> handleTaskAlreadyCompletedException(TaskAlreadyCompletedException e){
        return new ResponseEntity<>("Error:" + e.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TaskMoveNotAllowedException.class)
    public ResponseEntity<String> handleTaskMoveNotAllowedException(TaskMoveNotAllowedException e){
        return new ResponseEntity<>("Error: " + e.getMessage(),HttpStatus.BAD_REQUEST);
    }
}
