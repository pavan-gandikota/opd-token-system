package com.opd.token.controller;


import com.opd.token.dto.BookRequestDTO;
import com.opd.token.dto.EmergencyRequestDTO;
import com.opd.token.dto.TokenDTO;
import com.opd.token.model.*;
import com.opd.token.service.TokenService;
import com.opd.token.service.AllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    @Autowired
    private TokenService tokenService;

    @GetMapping("/health")
    public String health() {
        return "OPD Token System is running!";
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookToken(@RequestBody BookRequestDTO request) {
        try {
            Token token = tokenService.bookToken(
                    request.getSlotId(),
                    request.getPatientName(),
                    request.getPatientType()
            );
            TokenDTO tokenDTO = convertToDTO(token);
            return ResponseEntity.ok(tokenDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage())
            );
        }
    }

    @PostMapping("/emergency")
    public ResponseEntity<?> addEmergency(@RequestBody EmergencyRequestDTO request) {
        try {
            Token token = tokenService.addEmergencyPatient(
                    request.getSlotId(),
                    request.getPatientName()
            );
            TokenDTO tokenDTO = convertToDTO(token);
            return ResponseEntity.ok(tokenDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage())
            );
        }
    }

    @GetMapping
    public List<TokenDTO> getAllTokens() {
        List<Token> tokens = tokenService.getAllTokens();
        return tokens.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/slot/{slotId}")
    public List<TokenDTO> getTokensBySlot(@PathVariable Long slotId) {
        List<Token> tokens = tokenService.getTokensBySlot(slotId);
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
