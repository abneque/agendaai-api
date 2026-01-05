package com.dabs.agendaai.Service;

import com.dabs.agendaai.Domain.Patient;

import java.util.List;

public interface PatientService {

    List<Patient> getAllPatients();
    Patient getPatientById(Integer patientId);
    void createPatient(Patient patient);
}
