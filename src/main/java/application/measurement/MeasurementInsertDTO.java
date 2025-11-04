package application.measurement;

public record MeasurementInsertDTO(String sensorId, String unit, String value) {
    public MeasurementInsertDTO(Measurement data) {
        this(data.getSensorId(), data.getUnit(), data.getValue());
    }   
}
