package com.opd.token.dto;

import com.opd.token.model.PatientType;
import java.time.LocalDateTime;

public class TokenDTO {
    private Long id;
    private String patientName;
    private PatientType patientType;
    private LocalDateTime bookedAt;
    private boolean isActive;
    private Long slotId;
    private int priorityScore;

    // Constructors
    public TokenDTO() {}

    public TokenDTO(Long id, String patientName, PatientType patientType,
                    LocalDateTime bookedAt, boolean isActive, Long slotId, int priorityScore) {
        this.id = id;
        this.patientName = patientName;
        this.patientType = patientType;
        this.bookedAt = bookedAt;
        this.isActive = isActive;
        this.slotId = slotId;
        this.priorityScore = priorityScore;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public PatientType getPatientType() { return patientType; }
    public void setPatientType(PatientType patientType) { this.patientType = patientType; }

    public LocalDateTime getBookedAt() { return bookedAt; }
    public void setBookedAt(LocalDateTime bookedAt) { this.bookedAt = bookedAt; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public int getPriorityScore() { return priorityScore; }
    public void setPriorityScore(int priorityScore) { this.priorityScore = priorityScore; }
}