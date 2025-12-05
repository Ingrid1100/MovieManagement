package moviemanagement.filmmicroservice.Controllers;

import moviemanagement.filmmicroservice.Domain.ActorFilm;
import moviemanagement.filmmicroservice.Infrastructure.ActorFilmInfrastructure;
import moviemanagement.filmmicroservice.Service.ActorFilmService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actorfilms")
public class ActorFilmController {
    private ActorFilmService actorFilmService;

    public ActorFilmController(ActorFilmInfrastructure actorFilmInfrastructure) {
        this.actorFilmService = new ActorFilmService(actorFilmInfrastructure);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addActorFilm(@RequestBody ActorFilm actorFilm) {
        if (actorFilmService.addActorFilm(actorFilm)) {
            return ResponseEntity.ok("ActorFilm added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add ActorFilm");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateActorFilm(@RequestBody ActorFilm actorFilm, @PathVariable String id) {
        return actorFilmService.updateActorFilm(actorFilm);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteActorFilm(@PathVariable int id) {
        return actorFilmService.deleteActorFilm(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllActorFilms() {
        return ResponseEntity.ok(actorFilmService.getAllActorFilms());
    }

    @GetMapping("/actor/{id}")
    public List<ActorFilm> getFilmsByActor(@PathVariable int id) {
        return actorFilmService.getActorFilmsByName(id);
    }

    @GetMapping("/movies/names")
    public ResponseEntity<?> getMovieNameMap() {
        return ResponseEntity.ok(actorFilmService.getMovieNameMap());
    }
}
