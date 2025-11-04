package application.measurement;

public record MeasurementDTO(long id, String sensorId, String unit, String value) {
    public MeasurementDTO(Measurement data) {
        this(data.getId(), data.getSensorId(), data.getUnit(), data.getValue());
    }
}