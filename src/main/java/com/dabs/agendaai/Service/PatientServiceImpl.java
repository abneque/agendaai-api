package com.dabs.agendaai.Service;

import com.dabs.agendaai.Domain.Patient;
import com.dabs.agendaai.Exception.PatientNotFoundException;
import com.dabs.agendaai.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    private ArrayList<Patient> patientList = new ArrayList<>();

    public PatientServiceImpl(){
    }

    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }

    public Patient getPatientById(Integer patientId){
        var dbResult = patientRepository.findById(patientId);
        if (dbResult.isEmpty()){
            throw new PatientNotFoundException(patientId);
        }
        return dbResult.get();
    }

    public void createPatient(Patient patient){
        patientRepository.save(patient);
    }

}
