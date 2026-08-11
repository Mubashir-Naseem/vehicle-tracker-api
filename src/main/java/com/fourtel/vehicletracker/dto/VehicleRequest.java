package com.fourtel.vehicletracker.dto;

import com.fourtel.vehicletracker.model.VehicleStatus;
import com.fourtel.vehicletracker.model.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VehicleRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "registrationNumber is required")
    private String registrationNumber;

    @NotNull(message = "type is required")
    private VehicleType type;

    private VehicleStatus status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }
}
