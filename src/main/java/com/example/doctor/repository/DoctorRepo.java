package com.example.doctor.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.doctor.model.Doctor;
import java.util.List;


public interface DoctorRepo extends JpaRepository<Doctor, Long> {
    Doctor findByName(String name);
    List<Doctor> findBySpecialization(String specialization);
}
