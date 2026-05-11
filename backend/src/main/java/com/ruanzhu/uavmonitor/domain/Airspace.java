package com.ruanzhu.uavmonitor.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "airspaces")
public class Airspace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "\u7a7a\u57df\u540d\u79f0\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false, length = 100)
    private String name;

    @NotNull(message = "\u7a7a\u57df\u7c7b\u578b\u4e0d\u80fd\u4e3a\u7a7a")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AirspaceType type;

    @NotBlank(message = "\u591a\u8fb9\u5f62\u5750\u6807\u4e0d\u80fd\u4e3a\u7a7a")
    @Lob
    @Column(name = "polygon_json", nullable = false, columnDefinition = "LONGTEXT")
    private String polygonJson;

    @Lob
    private String description;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AirspaceType getType() {
        return type;
    }

    public void setType(AirspaceType type) {
        this.type = type;
    }

    public String getPolygonJson() {
        return polygonJson;
    }

    public void setPolygonJson(String polygonJson) {
        this.polygonJson = polygonJson;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
