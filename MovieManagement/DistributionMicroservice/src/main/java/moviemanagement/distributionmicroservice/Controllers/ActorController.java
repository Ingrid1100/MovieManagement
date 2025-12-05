package moviemanagement.distributionmicroservice.Controllers;

import moviemanagement.distributionmicroservice.Domain.Actor;
import moviemanagement.distributionmicroservice.Infrastructure.ActorInfrastructure;
import moviemanagement.distributionmicroservice.Service.ActorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/actors")
public class ActorController {
    private ActorService actorService;

    public ActorController(ActorInfrastructure actorInfrastructure) {
        this.actorService = new ActorService(actorInfrastructure);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addActor(@RequestBody Actor actor) {
        if (actorService.addActor(actor)) {
            return ResponseEntity.ok("Actor added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add user");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateActor(@RequestBody Actor actor, @PathVariable String id) {
        return actorService.updateActor(actor);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteActor(@PathVariable int id) {
        return actorService.deleteActor(id);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllActors() {
        return ResponseEntity.ok(actorService.getAllActors());
    }

    @GetMapping("actors/names")
    public ResponseEntity<?> getActorNameMap() {
        return ResponseEntity.ok(actorService.getActorNameMap());
    }
}
