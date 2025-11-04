package application.measurement;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MeasurementRepository extends JpaRepository<Measurement, Long> {
    public Optional<Measurement> findBySensorId(String sensorId);
}