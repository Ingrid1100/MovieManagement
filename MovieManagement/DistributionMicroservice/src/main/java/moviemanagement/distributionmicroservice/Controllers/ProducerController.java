package moviemanagement.distributionmicroservice.Controllers;

import moviemanagement.distributionmicroservice.Domain.Producer;
import moviemanagement.distributionmicroservice.Infrastructure.ProducerInfrastructure;
import moviemanagement.distributionmicroservice.Service.ProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producers")
public class ProducerController {
    private ProducerService producerService;

    public ProducerController(ProducerInfrastructure producerInfrastructure) {
        this.producerService = new ProducerService(producerInfrastructure);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addProducer(@RequestBody Producer producer) {
        if (producerService.addProducer(producer)) {
            return ResponseEntity.ok("Producer added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add user");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateProducer(@RequestBody Producer producer, @PathVariable String id) {
        return producerService.updateProducer(producer);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteProducer(@PathVariable int id) {
        return producerService.deleteProducer(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllProducers() {
        return ResponseEntity.ok(producerService.getAllProducers());
    }

    @GetMapping("/movies/names")
    public ResponseEntity<?> getMovieNameMap() {
        return ResponseEntity.ok(producerService.getMovieNameMap());
    }

    @GetMapping("producers/names")
    public ResponseEntity<?> getProducerNameMap() {
        return ResponseEntity.ok(producerService.getProducerNameMap());
    }

    @GetMapping("/all/names")
    public ResponseEntity<?> getAllProducersName() {
        return ResponseEntity.ok(producerService.getAllProducersName());
    }
}
