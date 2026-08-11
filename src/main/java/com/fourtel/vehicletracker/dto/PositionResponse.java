package com.fourtel.vehicletracker.dto;

import com.fourtel.vehicletracker.model.VehiclePosition;

import java.time.Instant;

public class PositionResponse {

    private Long id;
    private Double latitude;
    private Double longitude;
    private Double speedKmh;
    private Instant recordedAt;

    public static PositionResponse from(VehiclePosition position) {
        PositionResponse response = new PositionResponse();
        response.id = position.getId();
        response.latitude = position.getLatitude();
        response.longitude = position.getLongitude();
        response.speedKmh = position.getSpeedKmh();
        response.recordedAt = position.getRecordedAt();
        return response;
    }

    public Long getId() {
        return id;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public Double getSpeedKmh() {
        return speedKmh;
    }

    public Instant getRecordedAt() {
        return recordedAt;
    }
}
