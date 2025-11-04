package application.measurement;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "measurements")
@Getter
@Setter
@NoArgsConstructor
public class Measurement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "sensor_id", nullable = false)
    private String sensorId;
    @Column(nullable = false)
    private String unit;
    @Column(nullable = false)
    private String value;

    public Measurement(String sensorId, String unit, String value) {
        this.sensorId = sensorId;
        this.unit = unit;
        this.value = value;
    }

    public Measurement(MeasurementDTO data) {
        this.id = data.id();
        this.sensorId = data.sensorId();
        this.unit = data.unit();
        this.value = data.value();
    }

    public Measurement(MeasurementInsertDTO data) {
        this.sensorId = data.sensorId();
        this.unit = data.unit();
        this.value = data.value();
    }
}
