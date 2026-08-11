package com.fourtel.vehicletracker.dto;

import com.fourtel.vehicletracker.model.Vehicle;
import com.fourtel.vehicletracker.model.VehicleStatus;
import com.fourtel.vehicletracker.model.VehicleType;

import java.time.Instant;

public class VehicleResponse {

    private Long id;
    private String name;
    private String registrationNumber;
    private VehicleType type;
    private VehicleStatus status;
    private Instant createdAt;
    private PositionResponse latestPosition;

    public static VehicleResponse from(Vehicle vehicle) {
        VehicleResponse response = new VehicleResponse();
        response.id = vehicle.getId();
        response.name = vehicle.getName();
        response.registrationNumber = vehicle.getRegistrationNumber();
        response.type = vehicle.getType();
        response.status = vehicle.getStatus();
        response.createdAt = vehicle.getCreatedAt();
        return response;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public PositionResponse getLatestPosition() {
        return latestPosition;
    }

    public void setLatestPosition(PositionResponse latestPosition) {
        this.latestPosition = latestPosition;
    }
}
