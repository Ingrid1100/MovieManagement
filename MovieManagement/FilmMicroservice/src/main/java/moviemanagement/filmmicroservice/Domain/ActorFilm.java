package moviemanagement.filmmicroservice.Domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ActorFilm")
public class ActorFilm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idActorFilm;

    @Column(name = "idActor")
    private int idActor;

    @Column(name = "idFilm")
    private int idFilm;

    @Column(name = "role")
    private String role;

    public ActorFilm() {

    }

    public ActorFilm(int idActor, int idFilm, String role) {
        this.idActor = idActor;
        this.idFilm = idFilm;
        this.role = role;
    }

    public int getIdActorFilm() {
        return idActorFilm;
    }

    public void setIdActorFilm(int idActorFilm) {
        this.idActorFilm = idActorFilm;
    }

    public int getIdActor() {
        return idActor;
    }

    public void setIdActor(int idActor) {
        this.idActor = idActor;
    }

    public int getIdFilm() {
        return idFilm;
    }

    public void setIdFilm(int idFilm) {
        this.idFilm = idFilm;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
