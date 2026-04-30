package com.hospital.hospital_management.service;

import com.hospital.hospital_management.entity.Patient;
import com.hospital.hospital_management.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PatientServiceTest {

    @Test
    void testGetAllPatients() {

        PatientRepository repo = Mockito.mock(PatientRepository.class);
        PatientService service = new PatientService();

        try {
            var field = PatientService.class.getDeclaredField("repo");
            field.setAccessible(true);
            field.set(service, repo);
        } catch (Exception e) { }

        Mockito.when(repo.findAll()).thenReturn(Arrays.asList(
                new Patient(),
                new Patient(),
                new Patient()
        ));

        List<Patient> patients = service.getAllPatients();

        assertEquals(3, patients.size());
    }
}