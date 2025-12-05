package moviemanagement.distributionmicroservice.Controllers;

import moviemanagement.distributionmicroservice.Domain.Regizor;
import moviemanagement.distributionmicroservice.Infrastructure.RegizorInfrastructure;
import moviemanagement.distributionmicroservice.Service.RegizorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/regizors")
public class RegizorController {
    private RegizorService regizorService;

    public RegizorController(RegizorInfrastructure regizorInfrastructure) {
        this.regizorService = new RegizorService(regizorInfrastructure);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addRegizor(@RequestBody Regizor regizor) {
        if (regizorService.addRegizor(regizor)) {
            return ResponseEntity.ok("Regizor added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add regizor");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateRegizor(@RequestBody Regizor regizor, @PathVariable String id) {
        return regizorService.updateRegizor(regizor);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteRegizor(@PathVariable int id) {
        return regizorService.deleteRegizor(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllRegizors() {
        return ResponseEntity.ok(regizorService.getAllRegizors());
    }

    @GetMapping("/movies/names")
    public ResponseEntity<?> getMovieNameMap() {
        return ResponseEntity.ok(regizorService.getMovieNameMap());
    }

    @GetMapping("regizors/names")
    public ResponseEntity<?> getRegizorNameMap() {
        return ResponseEntity.ok(regizorService.getRegizorNameMap());
    }

    @GetMapping("/all/names")
    public ResponseEntity<?> getAllRegizorsName() {
        return ResponseEntity.ok(regizorService.getAllRegizorsName());
    }
}