package application.measurement;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MeasurementService {
    @Autowired
    private MeasurementRepository measRepo;

    public Iterable<MeasurementDTO> getAll() {
        return measRepo.findAll().stream().map(MeasurementDTO::new).toList();
    }

    public MeasurementDTO insert(MeasurementInsertDTO data) {
        return new MeasurementDTO(measRepo.save(new Measurement(data)));
    }

    public MeasurementDTO getOne(long id) {
        Optional<Measurement> result = measRepo.findById(id);

        if(result.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aferição não encontrada"
            );
        }

        return new MeasurementDTO(result.get());
    }

    public MeasurementDTO update(long id, MeasurementInsertDTO measurementData) {
        Optional<Measurement> result = measRepo.findById(id);

        if (result.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aferição não encontrada"
            );
        }

        result.get().setSensorId(measurementData.sensorId());
        result.get().setUnit(measurementData.unit());
        result.get().setValue(measurementData.value());

        return new MeasurementDTO(measRepo.save(result.get()));

    }

    public void delete(long id) {
        if(!measRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aferição não encontrada"
            );
        }
        measRepo.deleteById(id);
    }

}
