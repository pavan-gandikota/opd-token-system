package com.opd.token.dto;

import java.util.ArrayList;
import java.util.List;

public class DoctorDTO {
    private Long id;
    private String name;
    private List<Long> slotIds = new ArrayList<>();

    // Constructors
    public DoctorDTO() {}

    public DoctorDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Long> getSlotIds() { return slotIds; }
    public void setSlotIds(List<Long> slotIds) { this.slotIds = slotIds; }
}