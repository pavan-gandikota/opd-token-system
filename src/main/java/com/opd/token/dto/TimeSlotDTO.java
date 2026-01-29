package com.opd.token.dto;

import java.time.LocalTime;

public class TimeSlotDTO {
    private Long id;
    private LocalTime startTime;
    private LocalTime endTime;
    private int maxCapacity;
    private int currentOccupancy;
    private Long doctorId;
    private boolean isFull;

    // Constructors
    public TimeSlotDTO() {}

    public TimeSlotDTO(Long id, LocalTime startTime, LocalTime endTime,
                       int maxCapacity, int currentOccupancy, Long doctorId) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxCapacity = maxCapacity;
        this.currentOccupancy = currentOccupancy;
        this.doctorId = doctorId;
        this.isFull = currentOccupancy >= maxCapacity;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }

    public int getCurrentOccupancy() { return currentOccupancy; }
    public void setCurrentOccupancy(int currentOccupancy) {
        this.currentOccupancy = currentOccupancy;
        this.isFull = currentOccupancy >= maxCapacity;
    }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public boolean isFull() { return isFull; }
}