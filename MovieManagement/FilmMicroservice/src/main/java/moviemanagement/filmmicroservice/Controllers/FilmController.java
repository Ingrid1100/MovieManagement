package moviemanagement.filmmicroservice.Controllers;

import moviemanagement.filmmicroservice.Domain.Film;
import moviemanagement.filmmicroservice.Infrastructure.FilmInfrastructure;
import moviemanagement.filmmicroservice.Service.FilmService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/films")
public class FilmController {
    private FilmService filmService;

    public FilmController(FilmInfrastructure filmInfrastructure) {
        this.filmService = new FilmService(filmInfrastructure);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addFilm(@RequestBody Film film) {
        if (filmService.addFilm(film)) {
            return ResponseEntity.ok("Film added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add film");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateFilm(@RequestBody Film film, @PathVariable String id) {
        return filmService.updateFilm(film);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteFilm(@PathVariable int id) {
        return filmService.deleteFilm(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllFilms() {
        return ResponseEntity.ok(filmService.getAllFilms());
    }

    @GetMapping("/movies/{id}")
    public ResponseEntity<?> getMoviesByRegizorId(@PathVariable int id) {
        return ResponseEntity.ok(filmService.getMoviesByRegizorId(id));
    }

    @GetMapping("/movies/scenarist/{id}")
    public ResponseEntity<?> getMoviesByScenaristId(@PathVariable int id) {
        return ResponseEntity.ok(filmService.getMoviesByScenaristId(id));
    }

    @GetMapping("/movies/producer/{id}")
    public ResponseEntity<?> getMoviesByProducerId(@PathVariable int id) {
        return ResponseEntity.ok(filmService.getMoviesByProducerId(id));
    }

    @GetMapping("/filter")
    public ResponseEntity<?> getFilteredFilms(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String releaseYear) {
        return ResponseEntity.ok(filmService.getFilteredFilms(type, category, releaseYear));
    }

    @GetMapping("/types")
    public ResponseEntity<?> getAllMovieTypes() {
        return ResponseEntity.ok(filmService.getAllMovieTypes());
    }

    @GetMapping("/categories")
    public ResponseEntity<?> getAllCategories() {
        return ResponseEntity.ok(filmService.getAllCategories());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchFilmByTitle(@RequestParam String title) {
        return ResponseEntity.ok(filmService.searchFilmByTitle(title));
    }
}
