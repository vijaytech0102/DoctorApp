package com.example.doctor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.doctor.model.Doctor;
import com.example.doctor.repository.DoctorRepo;

@Service
public class DoctorService {
    
    @Autowired
    private final DoctorRepo doctorRepo=null;

// create
 public Doctor saveDoctor(Doctor doctor) {
    return doctorRepo.save(doctor);
}

// Display all the doctors
public List<Doctor> getAllDoctors() {
    return doctorRepo.findAll();
}

// Display doctor by id
public Doctor getDoctorById(Long id) {
    return doctorRepo.findById(id).orElse(null);
}
public Doctor getDoctorByName(String name)
{
    Doctor doc= doctorRepo.findByName(name);
    return doc;
}

public List<Doctor> getDoctorBySpecialization(String name)
{
    List<Doctor> doc= doctorRepo.findBySpecialization(name);
    return doc;
}


// Update doctor
public Doctor updateDoctor(Long id, Doctor doctor) {
    Doctor oldDoctor= doctorRepo.findById(id).orElse(null);
    if(oldDoctor!=null){
         String name=doctor.getName();
        oldDoctor.setName(name);
        oldDoctor.setSpecialization(doctor.getSpecialization());
        return doctorRepo.save(oldDoctor);    
    }
    return null;
}

// Delete doctor
public String deleteDoctor(Long id) {
    doctorRepo.deleteById(id);
    return "Doctor with id "+id+" is deleted successfully.";
}

}