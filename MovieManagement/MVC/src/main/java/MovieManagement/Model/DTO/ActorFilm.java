package MovieManagement.Model.DTO;

public class ActorFilm {
    private int idActorFilm;
    private int idActor;
    private int idFilm;
    private String role;

    public ActorFilm() {

    }

    public ActorFilm(int idActorFilm, int idActor, int idFilm, String role) {
        this.idActorFilm = idActorFilm;
        this.idActor = idActor;
        this.idFilm = idFilm;
        this.role = role;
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

    @Override
    public String toString() {
        return "ActorFilm{" +
                "idActorFilm=" + idActorFilm +
                ", idActor=" + idActor +
                ", idFilm=" + idFilm +
                ", role='" + role + '\'' +
                '}';
    }
}