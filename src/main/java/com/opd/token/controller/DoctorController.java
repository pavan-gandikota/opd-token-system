package com.opd.token.controller;

import com.opd.token.dto.DoctorDTO;
import com.opd.token.model.Doctor;
import com.opd.token.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @GetMapping
    public List<DoctorDTO> getAllDoctors() {
        List<Doctor> doctors = doctorRepository.findAll();
        return doctors.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @PostMapping
    public DoctorDTO addDoctor(@RequestBody DoctorDTO doctorDTO) {
        Doctor doctor = new Doctor(doctorDTO.getName());
        Doctor savedDoctor = doctorRepository.save(doctor);
        return convertToDTO(savedDoctor);
    }

    private DoctorDTO convertToDTO(Doctor doctor) {
        DoctorDTO dto = new DoctorDTO(doctor.getId(), doctor.getName());
        // Add slot IDs if needed
        doctor.getTimeSlots().forEach(slot -> dto.getSlotIds().add(slot.getId()));
        return dto;
    }
}