package com.example.doctor.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.doctor.model.Doctor;
import com.example.doctor.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    
    @Autowired
    private final DoctorService doctorService=null;
    
    // create
    @PostMapping("/add")
    public Doctor saveDoctor(@RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.saveDoctor(doctor);
        return savedDoctor;
    }

    // Display all the doctors
    @GetMapping("/all")
    public List<Doctor> getAllDoctors() {
        List<Doctor> list=doctorService.getAllDoctors();
        return list;
    }

    // Display doctor by id
    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return doctor;
    }

    @GetMapping("name/{name}")
    public Doctor getDoctorByNme(@PathVariable String name) {
        Doctor doctor = doctorService.getDoctorByName(name);
        return doctor;
    }

     @GetMapping("specialization/{specialization}")
    public List<Doctor> getDoctorBySpecialization(@PathVariable String specialization) {
        List<Doctor> list = doctorService.getDoctorBySpecialization(specialization);
        return list;
    }
    // Update doctor
    @PutMapping("/update/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return updatedDoctor;
    }

    // Delete doctor
    @DeleteMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        return doctorService.deleteDoctor(id);
    }
}
