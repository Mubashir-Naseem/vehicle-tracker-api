package com.fourtel.vehicletracker.service;

import com.fourtel.vehicletracker.dto.PositionRequest;
import com.fourtel.vehicletracker.dto.PositionResponse;
import com.fourtel.vehicletracker.dto.VehicleRequest;
import com.fourtel.vehicletracker.dto.VehicleResponse;
import com.fourtel.vehicletracker.exception.DuplicateResourceException;
import com.fourtel.vehicletracker.exception.ResourceNotFoundException;
import com.fourtel.vehicletracker.model.Vehicle;
import com.fourtel.vehicletracker.model.VehiclePosition;
import com.fourtel.vehicletracker.model.VehicleStatus;
import com.fourtel.vehicletracker.repository.VehiclePositionRepository;
import com.fourtel.vehicletracker.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehiclePositionRepository positionRepository;

    public VehicleService(VehicleRepository vehicleRepository, VehiclePositionRepository positionRepository) {
        this.vehicleRepository = vehicleRepository;
        this.positionRepository = positionRepository;
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(this::toResponseWithLatestPosition)
                .toList();
    }

    @Transactional(readOnly = true)
    public VehicleResponse getVehicle(Long id) {
        Vehicle vehicle = findVehicleOrThrow(id);
        return toResponseWithLatestPosition(vehicle);
    }

    public VehicleResponse createVehicle(VehicleRequest request) {
        if (vehicleRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new DuplicateResourceException(
                    "A vehicle with registration number '" + request.getRegistrationNumber() + "' already exists");
        }

        Vehicle vehicle = new Vehicle(
                request.getName(),
                request.getRegistrationNumber(),
                request.getType(),
                request.getStatus() != null ? request.getStatus() : VehicleStatus.ACTIVE);

        return VehicleResponse.from(vehicleRepository.save(vehicle));
    }

    public VehicleResponse updateVehicle(Long id, VehicleRequest request) {
        Vehicle vehicle = findVehicleOrThrow(id);

        vehicleRepository.findByRegistrationNumber(request.getRegistrationNumber())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "A vehicle with registration number '" + request.getRegistrationNumber() + "' already exists");
                });

        vehicle.setName(request.getName());
        vehicle.setRegistrationNumber(request.getRegistrationNumber());
        vehicle.setType(request.getType());
        if (request.getStatus() != null) {
            vehicle.setStatus(request.getStatus());
        }

        return toResponseWithLatestPosition(vehicleRepository.save(vehicle));
    }

    public void deleteVehicle(Long id) {
        Vehicle vehicle = findVehicleOrThrow(id);
        vehicleRepository.delete(vehicle);
    }

    public PositionResponse recordPosition(Long vehicleId, PositionRequest request) {
        Vehicle vehicle = findVehicleOrThrow(vehicleId);

        VehiclePosition position = new VehiclePosition(
                vehicle, request.getLatitude(), request.getLongitude(), request.getSpeedKmh());

        return PositionResponse.from(positionRepository.save(position));
    }

    @Transactional(readOnly = true)
    public List<PositionResponse> getPositionHistory(Long vehicleId) {
        findVehicleOrThrow(vehicleId);
        return positionRepository.findByVehicleIdOrderByRecordedAtDesc(vehicleId).stream()
                .map(PositionResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public PositionResponse getLatestPosition(Long vehicleId) {
        findVehicleOrThrow(vehicleId);
        return positionRepository.findFirstByVehicleIdOrderByRecordedAtDesc(vehicleId)
                .map(PositionResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No position recorded yet for vehicle id " + vehicleId));
    }

    private Vehicle findVehicleOrThrow(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id " + id));
    }

    private VehicleResponse toResponseWithLatestPosition(Vehicle vehicle) {
        VehicleResponse response = VehicleResponse.from(vehicle);
        positionRepository.findFirstByVehicleIdOrderByRecordedAtDesc(vehicle.getId())
                .ifPresent(position -> response.setLatestPosition(PositionResponse.from(position)));
        return response;
    }
}
