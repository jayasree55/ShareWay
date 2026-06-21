package com.shareway.dto;

public class CommuteRequest {
    private Long userId;
    private String role; // "DRIVER" or "RIDER"
    private String startLocationName;
    private Double startLat;
    private Double startLng;
    private String endLocationName;
    private Double endLat;
    private Double endLng;
    private String departureStart; // "HH:mm"
    private String departureEnd;   // "HH:mm"
    private Integer seatsAvailable;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStartLocationName() {
        return startLocationName;
    }

    public void setStartLocationName(String startLocationName) {
        this.startLocationName = startLocationName;
    }

    public Double getStartLat() {
        return startLat;
    }

    public void setStartLat(Double startLat) {
        this.startLat = startLat;
    }

    public Double getStartLng() {
        return startLng;
    }

    public void setStartLng(Double startLng) {
        this.startLng = startLng;
    }

    public String getEndLocationName() {
        return endLocationName;
    }

    public void setEndLocationName(String endLocationName) {
        this.endLocationName = endLocationName;
    }

    public Double getEndLat() {
        return endLat;
    }

    public void setEndLat(Double endLat) {
        this.endLat = endLat;
    }

    public Double getEndLng() {
        return endLng;
    }

    public void setEndLng(Double endLng) {
        this.endLng = endLng;
    }

    public String getDepartureStart() {
        return departureStart;
    }

    public void setDepartureStart(String departureStart) {
        this.departureStart = departureStart;
    }

    public String getDepartureEnd() {
        return departureEnd;
    }

    public void setDepartureEnd(String departureEnd) {
        this.departureEnd = departureEnd;
    }

    public Integer getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(Integer seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }
}
