package com.opd.token.dto;

public class EmergencyRequestDTO {
    private Long slotId;
    private String patientName;

    // Getters and Setters
    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
}