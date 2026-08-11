package com.fourtel.vehicletracker.repository;

import com.fourtel.vehicletracker.model.VehiclePosition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehiclePositionRepository extends JpaRepository<VehiclePosition, Long> {

    List<VehiclePosition> findByVehicleIdOrderByRecordedAtDesc(Long vehicleId);

    Optional<VehiclePosition> findFirstByVehicleIdOrderByRecordedAtDesc(Long vehicleId);
}
