package com.fourtel.vehicletracker.service;

import com.fourtel.vehicletracker.dto.VehicleRequest;
import com.fourtel.vehicletracker.dto.VehicleResponse;
import com.fourtel.vehicletracker.exception.DuplicateResourceException;
import com.fourtel.vehicletracker.exception.ResourceNotFoundException;
import com.fourtel.vehicletracker.model.Vehicle;
import com.fourtel.vehicletracker.model.VehicleStatus;
import com.fourtel.vehicletracker.model.VehicleType;
import com.fourtel.vehicletracker.repository.VehiclePositionRepository;
import com.fourtel.vehicletracker.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private VehiclePositionRepository positionRepository;

    @InjectMocks
    private VehicleService vehicleService;

    private VehicleRequest request;

    @BeforeEach
    void setUp() {
        request = new VehicleRequest();
        request.setName("Central Coast 402");
        request.setRegistrationNumber("NR-402");
        request.setType(VehicleType.TRAIN);
        request.setStatus(VehicleStatus.ACTIVE);
    }

    @Test
    void createVehicle_savesAndReturnsVehicle_whenRegistrationNumberIsUnique() {
        when(vehicleRepository.existsByRegistrationNumber("NR-402")).thenReturn(false);
        when(vehicleRepository.save(any(Vehicle.class))).thenAnswer(invocation -> {
            Vehicle vehicle = invocation.getArgument(0);
            return vehicle;
        });

        VehicleResponse response = vehicleService.createVehicle(request);

        assertThat(response.getName()).isEqualTo("Central Coast 402");
        assertThat(response.getRegistrationNumber()).isEqualTo("NR-402");
        assertThat(response.getType()).isEqualTo(VehicleType.TRAIN);
        verify(vehicleRepository).save(any(Vehicle.class));
    }

    @Test
    void createVehicle_throwsDuplicateResourceException_whenRegistrationNumberAlreadyExists() {
        when(vehicleRepository.existsByRegistrationNumber("NR-402")).thenReturn(true);

        assertThatThrownBy(() -> vehicleService.createVehicle(request))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("NR-402");

        verify(vehicleRepository, never()).save(any(Vehicle.class));
    }

    @Test
    void getVehicle_throwsResourceNotFoundException_whenVehicleDoesNotExist() {
        when(vehicleRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> vehicleService.getVehicle(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }
}
