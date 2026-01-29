package com.opd.token.model;



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;

    @Enumerated(EnumType.STRING)
    private PatientType patientType;

    private LocalDateTime bookedAt;
    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "slot_id")
    private TimeSlot timeSlot;

    private int priorityScore;

    // Constructors
    public Token() {}

    public Token(String patientName, PatientType patientType, TimeSlot timeSlot) {
        this.patientName = patientName;
        this.patientType = patientType;
        this.timeSlot = timeSlot;
        this.bookedAt = LocalDateTime.now();
        this.priorityScore = calculatePriorityScore();
    }

    // Simple priority calculation
    private int calculatePriorityScore() {
        return switch(patientType) {
            case EMERGENCY -> 100;
            case PRIORITY -> 90;
            case FOLLOW_UP -> 80;
            case ONLINE -> 70;
            case WALK_IN -> 60;
        };
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public PatientType getPatientType() { return patientType; }
    public void setPatientType(PatientType patientType) {
        this.patientType = patientType;
        this.priorityScore = calculatePriorityScore();
    }

    public LocalDateTime getBookedAt() { return bookedAt; }
    public void setBookedAt(LocalDateTime bookedAt) { this.bookedAt = bookedAt; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public TimeSlot getTimeSlot() { return timeSlot; }
    public void setTimeSlot(TimeSlot timeSlot) { this.timeSlot = timeSlot; }

    public int getPriorityScore() { return priorityScore; }
}
