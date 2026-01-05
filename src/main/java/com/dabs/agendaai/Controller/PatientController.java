package com.dabs.agendaai.Controller;

import com.dabs.agendaai.Domain.Patient;
import com.dabs.agendaai.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    public List<Patient> Get(){
        return patientService.getAllPatients();
    }

    @GetMapping("/{patientId}")
    public Patient Get(@PathVariable Integer patientId){
        return patientService.getPatientById(patientId);
    }

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public void Post(@RequestBody Patient newPatient){
        patientService.createPatient(newPatient);
    }
}
