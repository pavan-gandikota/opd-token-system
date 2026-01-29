package com.opd.token.config;

import com.opd.token.model.*;
import com.opd.token.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.time.LocalTime;
import java.util.List;

@Component
public class DataInitializer {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private TokenRepository tokenRepository;

    @PostConstruct
    public void init() {
        System.out.println("\n🎯 Initializing OPD Simulation with 3 Doctors...\n");

        // Create 3 Doctors
        Doctor doctor1 = new Doctor("Dr. Smith");
        Doctor doctor2 = new Doctor("Dr. Johnson");
        Doctor doctor3 = new Doctor("Dr. Williams");

        doctorRepository.saveAll(List.of(doctor1, doctor2, doctor3));

        // Create Time Slots for each doctor (9 AM to 4 PM, 1-hour slots)
        createSlotsForDoctor(doctor1);
        createSlotsForDoctor(doctor2);
        createSlotsForDoctor(doctor3);

        System.out.println(" Setup Complete!");
        System.out.println(" 3 Doctors created with time slots");
        System.out.println(" API is ready at http://localhost:8080");
        System.out.println(" H2 Console: http://localhost:8080/h2-console");
        System.out.println("\n Available Endpoints:");
        System.out.println("  GET  /api/doctors      - List all doctors");
        System.out.println("  GET  /api/slots        - List all time slots");
        System.out.println("  GET  /api/slots/available - Available slots");
        System.out.println("  POST /api/tokens/book  - Book a token");
        System.out.println("  POST /api/tokens/emergency - Emergency booking");
        System.out.println("  PUT  /api/tokens/{id}/cancel - Cancel token");
        System.out.println("  GET  /api/tokens       - List all tokens");
    }

    private void createSlotsForDoctor(Doctor doctor) {
        LocalTime start = LocalTime.of(9, 0);

        for (int i = 0; i < 7; i++) { // 7 slots from 9 AM to 4 PM
            LocalTime end = start.plusHours(1);
            TimeSlot slot = new TimeSlot(start, end, 5, doctor); // 5 patients per slot
            slotRepository.save(slot);
            start = end;
        }
    }
}
