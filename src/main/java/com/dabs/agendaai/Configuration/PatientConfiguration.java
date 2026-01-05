package com.dabs.agendaai.Configuration;

import com.dabs.agendaai.Service.PatientService;
import com.dabs.agendaai.Service.PatientServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PatientConfiguration {

    @Bean
    public PatientService patientService(){
        return new PatientServiceImpl();
    }
}
