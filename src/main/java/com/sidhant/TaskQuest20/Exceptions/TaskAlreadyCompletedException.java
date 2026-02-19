package com.sidhant.TaskQuest20.Exceptions;

public class TaskAlreadyCompletedException extends RuntimeException{
    public TaskAlreadyCompletedException(String m){
        super(m);
    }
}
