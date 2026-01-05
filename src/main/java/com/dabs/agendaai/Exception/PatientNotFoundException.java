package com.dabs.agendaai.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Resource not found")
public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(Integer id){
        super("Patient with " + id + "not found.");
    }
}
