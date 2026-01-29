package com.opd.token.dto;

import com.opd.token.model.PatientType;

public class BookRequestDTO {
    private Long slotId;
    private String patientName;
    private PatientType patientType;

    // Getters and Setters
    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public PatientType getPatientType() { return patientType; }
    public void setPatientType(PatientType patientType) { this.patientType = patientType; }
}