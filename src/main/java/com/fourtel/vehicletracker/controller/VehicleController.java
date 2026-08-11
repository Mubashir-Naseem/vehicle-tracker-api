package com.fourtel.vehicletracker.controller;

import com.fourtel.vehicletracker.dto.PositionRequest;
import com.fourtel.vehicletracker.dto.PositionResponse;
import com.fourtel.vehicletracker.dto.VehicleRequest;
import com.fourtel.vehicletracker.dto.VehicleResponse;
import com.fourtel.vehicletracker.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "${app.cors.allowed-origin:http://localhost:5173}")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public List<VehicleResponse> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/{id}")
    public VehicleResponse getVehicle(@PathVariable Long id) {
        return vehicleService.getVehicle(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponse createVehicle(@Valid @RequestBody VehicleRequest request) {
        return vehicleService.createVehicle(request);
    }

    @PutMapping("/{id}")
    public VehicleResponse updateVehicle(@PathVariable Long id, @Valid @RequestBody VehicleRequest request) {
        return vehicleService.updateVehicle(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
    }

    @PostMapping("/{id}/positions")
    @ResponseStatus(HttpStatus.CREATED)
    public PositionResponse recordPosition(@PathVariable Long id, @Valid @RequestBody PositionRequest request) {
        return vehicleService.recordPosition(id, request);
    }

    @GetMapping("/{id}/positions")
    public List<PositionResponse> getPositionHistory(@PathVariable Long id) {
        return vehicleService.getPositionHistory(id);
    }

    @GetMapping("/{id}/positions/latest")
    public PositionResponse getLatestPosition(@PathVariable Long id) {
        return vehicleService.getLatestPosition(id);
    }
}
