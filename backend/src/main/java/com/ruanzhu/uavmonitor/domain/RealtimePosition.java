package com.ruanzhu.uavmonitor.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "realtime_positions")
public class RealtimePosition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "\u65e0\u4eba\u673a\u7f16\u53f7\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(name = "drone_id", nullable = false, length = 50)
    private String droneId;

    @NotNull(message = "\u7eac\u5ea6\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false)
    private Double latitude;

    @NotNull(message = "\u7ecf\u5ea6\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false)
    private Double longitude;

    @NotNull(message = "\u9ad8\u5ea6\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false)
    private Double altitude;

    @NotNull(message = "\u901f\u5ea6\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false)
    private Double speed;

    @NotNull(message = "\u822a\u5411\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false)
    private Double heading;

    @NotNull(message = "\u65f6\u95f4\u4e0d\u80fd\u4e3a\u7a7a")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(nullable = false)
    private LocalDateTime timestamp;

    @NotNull(message = "\u6709\u6548\u6027\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(name = "is_valid", nullable = false)
    private Boolean valid = true;

    @PrePersist
    public void prePersist() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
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

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getAltitude() {
        return altitude;
    }

    public void setAltitude(Double altitude) {
        this.altitude = altitude;
    }

    public Double getSpeed() {
        return speed;
    }

    public void setSpeed(Double speed) {
        this.speed = speed;
    }

    public Double getHeading() {
        return heading;
    }

    public void setHeading(Double heading) {
        this.heading = heading;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Boolean getValid() {
        return valid;
    }

    public void setValid(Boolean valid) {
        this.valid = valid;
    }
}
