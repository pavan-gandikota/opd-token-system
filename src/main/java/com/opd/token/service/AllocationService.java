package com.opd.token.service;

import com.opd.token.model.TimeSlot;
import com.opd.token.model.Token;
import com.opd.token.repository.SlotRepository;
import com.opd.token.repository.TokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AllocationService {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private TokenRepository tokenRepository;

    public List<Token> getTokensByPriority(Long slotId) {
        List<Token> tokens = tokenRepository.findByTimeSlotId(slotId);

        // Sort by priority score (highest first)
        tokens.sort((t1, t2) -> Integer.compare(t2.getPriorityScore(), t1.getPriorityScore()));

        return tokens;
    }

    public int getAvailableCapacity(Long slotId) {
        TimeSlot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        return slot.getMaxCapacity() - slot.getCurrentOccupancy();
    }

    public List<TimeSlot> getAvailableSlots() {
        List<TimeSlot> allSlots = slotRepository.findAll();
        List<TimeSlot> availableSlots = new ArrayList<>();

        for (TimeSlot slot : allSlots) {
            if (slot.hasSpace()) {
                availableSlots.add(slot);
            }
        }

        return availableSlots;
    }
}
