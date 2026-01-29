package com.opd.token.controller;

import com.opd.token.model.TimeSlot;
import com.opd.token.service.AllocationService;
import com.opd.token.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class SlotController {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private AllocationService allocationService;

    @GetMapping
    public List<TimeSlot> getAllSlots() {
        return slotRepository.findAll();
    }

    @GetMapping("/available")
    public List<TimeSlot> getAvailableSlots() {
        return allocationService.getAvailableSlots();
    }

    @PostMapping
    public TimeSlot createSlot(@RequestBody TimeSlot slot) {
        return slotRepository.save(slot);
    }

    @GetMapping("/{id}/capacity")
    public int getAvailableCapacity(@PathVariable Long id) {
        return allocationService.getAvailableCapacity(id);
    }
}