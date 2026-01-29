package com.opd.token.service;

import com.opd.token.dto.TokenDTO;
import com.opd.token.model.*;
import com.opd.token.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TokenService {

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private SlotRepository slotRepository;

    public Token bookToken(Long slotId, String patientName, PatientType patientType) {
        TimeSlot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.isFull()) {
            throw new RuntimeException("Slot is full. Cannot book token.");
        }

        Token token = new Token(patientName, patientType, slot);
        slot.setCurrentOccupancy(slot.getCurrentOccupancy() + 1);

        tokenRepository.save(token);
        return token;
    }
    public List<Token> getTokensBySlot(Long slotId) {
        return tokenRepository.findByTimeSlotId(slotId);
    }
    public void cancelToken(Long tokenId) {
        Token token = tokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found"));

        if (!token.isActive()) {
            throw new RuntimeException("Token already cancelled");
        }

        token.setActive(false);
        TimeSlot slot = token.getTimeSlot();
        slot.setCurrentOccupancy(slot.getCurrentOccupancy() - 1);

        tokenRepository.save(token);

        // Try to allocate this free slot to waiting patients
        allocateWaitingPatients(slot);
    }

    private void allocateWaitingPatients(TimeSlot slot) {
        // Simple implementation: In real system, you'd have a waiting queue
        System.out.println("Slot " + slot.getId() + " has space now. Can allocate to waiting patients.");
    }

    public List<Token> getAllTokens() {
        return tokenRepository.findByIsActiveTrue();
    }

    public Token addEmergencyPatient(Long slotId, String patientName) {
        return bookToken(slotId, patientName, PatientType.EMERGENCY);
    }
    public List<TokenDTO> getAllTokenDTOs() {
        List<Token> tokens = tokenRepository.findByIsActiveTrue();
        return tokens.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private TokenDTO convertToDTO(Token token) {
        return new TokenDTO(
                token.getId(),
                token.getPatientName(),
                token.getPatientType(),
                token.getBookedAt(),
                token.isActive(),
                token.getTimeSlot().getId(),
                token.getPriorityScore()
        );
    }
}