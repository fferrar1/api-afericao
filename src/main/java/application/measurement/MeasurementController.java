package application.measurement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/measurements")
public class MeasurementController {
    @Autowired
    private MeasurementService measService;

    @PostMapping
    public MeasurementDTO insert(@RequestBody MeasurementInsertDTO newMeasurement) {
        return measService.insert(newMeasurement);
    }

    @GetMapping("/{id}")
    public MeasurementDTO getOne(@PathVariable long id) {
        return measService.getOne(id);
    }

    @GetMapping
    public Iterable<MeasurementDTO> getAll() {
        return measService.getAll();
    }

    @PutMapping("/{id}")
    public MeasurementDTO update(@PathVariable long id, @RequestBody MeasurementInsertDTO newData) {
        return measService.update(id, newData);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable long id) {
        measService.delete(id);
    }
}
