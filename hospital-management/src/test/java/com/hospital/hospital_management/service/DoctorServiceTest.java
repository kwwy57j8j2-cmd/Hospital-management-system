package com.hospital.hospital_management.service;

import com.hospital.hospital_management.entity.Doctor;
import com.hospital.hospital_management.repository.DoctorRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DoctorServiceTest {

    @Test
    void testGetAllDoctors() {

        DoctorRepository repo = Mockito.mock(DoctorRepository.class);
        DoctorService service = new DoctorService();

        java.lang.reflect.Field field;
        try {
            field = DoctorService.class.getDeclaredField("repo");
            field.setAccessible(true);
            field.set(service, repo);
        } catch (Exception e) { }

        Mockito.when(repo.findAll()).thenReturn(Arrays.asList(
                new Doctor(),
                new Doctor()
        ));

        List<Doctor> doctors = service.getAllDoctors();

        assertEquals(2, doctors.size());
    }
}