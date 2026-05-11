package com.ruanzhu.uavmonitor.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "flight_logs")
public class FlightLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "\u65e0\u4eba\u673a\u7f16\u53f7\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(name = "drone_id", nullable = false, length = 50)
    private String droneId;

    @NotNull(message = "\u8d77\u98de\u65f6\u95f4\u4e0d\u80fd\u4e3a\u7a7a")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @NotNull(message = "\u964d\u843d\u65f6\u95f4\u4e0d\u80fd\u4e3a\u7a7a")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @NotNull(message = "\u98de\u884c\u65f6\u957f\u4e0d\u80fd\u4e3a\u7a7a")
    @Column(nullable = false)
    private Integer duration;

    @Column(name = "area_id")
    private Long areaId;

    @NotNull(message = "\u98de\u884c\u72b6\u6001\u4e0d\u80fd\u4e3a\u7a7a")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FlightStatus status;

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

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }
}
