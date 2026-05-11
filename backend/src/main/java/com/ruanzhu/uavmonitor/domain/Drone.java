package com.ruanzhu.uavmonitor.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "drones")
public class Drone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "\u65e0\u4eba\u673a\u7f16\u53f7\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(name = "drone_id", nullable = false, unique = true, length = 50)
    private String droneId;

    @NotBlank(message = "\u578b\u53f7\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false, length = 50)
    private String model;

    @NotBlank(message = "\u673a\u4e3b\u59d3\u540d\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(name = "owner_name", nullable = false, length = 100)
    private String ownerName;

    @NotBlank(message = "\u8054\u7cfb\u65b9\u5f0f\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(name = "owner_contact", nullable = false, length = 50)
    private String ownerContact;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DroneStatus status = DroneStatus.ACTIVE;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDroneId() {
        return droneId;
    }

    public void setDroneId(String droneId) {
        this.droneId = droneId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerContact() {
        return ownerContact;
    }

    public void setOwnerContact(String ownerContact) {
        this.ownerContact = ownerContact;
    }

    public DroneStatus getStatus() {
        return status;
    }

    public void setStatus(DroneStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
