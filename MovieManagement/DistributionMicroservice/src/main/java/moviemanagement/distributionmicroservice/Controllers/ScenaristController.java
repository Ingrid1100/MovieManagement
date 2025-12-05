package moviemanagement.distributionmicroservice.Controllers;

import moviemanagement.distributionmicroservice.Domain.Scenarist;
import moviemanagement.distributionmicroservice.Infrastructure.ScenaristInfrastructure;
import moviemanagement.distributionmicroservice.Service.ScenaristService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/scenarists")
public class ScenaristController {
    private ScenaristService scenaristService;

    public ScenaristController(ScenaristInfrastructure scenaristInfrastructure) {
        this.scenaristService = new ScenaristService(scenaristInfrastructure);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addScenarist(@RequestBody Scenarist scenarist) {
        if (scenaristService.addScenarist(scenarist)) {
            return ResponseEntity.ok("Scenarist added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add scenarist");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateScenarist(@RequestBody Scenarist scenarist, @PathVariable String id) {
        return scenaristService.updateScenarist(scenarist);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteScenarist(@PathVariable int id) {
        return scenaristService.deleteScenarist(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllScenarists() {
        return ResponseEntity.ok(scenaristService.getAllScenarists());
    }

    @GetMapping("/movies/names")
    public ResponseEntity<?> getMovieNameMap() {
        return ResponseEntity.ok(scenaristService.getMovieNameMap());
    }

    @GetMapping("scenarists/names")
    public ResponseEntity<?> getScenaristNameMap() {
        return ResponseEntity.ok(scenaristService.getScenaristNameMap());
    }

    @GetMapping("/all/names")
    public ResponseEntity<?> getAllScenaristsName() {
        return ResponseEntity.ok(scenaristService.getAllScenaristsName());
    }
}