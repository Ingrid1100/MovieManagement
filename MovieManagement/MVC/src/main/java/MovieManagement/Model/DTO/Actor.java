package MovieManagement.Model.DTO;

import java.sql.Date;
import java.util.List;

public class Actor {
    private int idActor;
    private String name;
    private Date birthDate;
    private String nationality;
    private String image;
    private List<ActorFilm> actorFilmList;

    public Actor() {

    }

    public Actor(int idActor, String name, Date birthDate, String nationality, String image, List<ActorFilm> actorFilmList) {
        this.idActor = idActor;
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
        this.actorFilmList = actorFilmList;
    }

    public Actor(int idActor, String name, Date birthDate, String nationality, String image) {
        this.idActor = idActor;
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
    }

    public Actor(String name, Date birthDate, String nationality, String image, List<ActorFilm> actorFilmList) {
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
        this.actorFilmList = actorFilmList;
    }

    public Actor(String name, Date birthDate, String nationality, String image) {
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
    }

    public int getIdActor() {
        return idActor;
    }

    public void setIdActor(int idActor) {
        this.idActor = idActor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<ActorFilm> getActorFilmList() {
        return actorFilmList;
    }

    public void setActorFilmList(List<ActorFilm> actorFilmList) {
        this.actorFilmList = actorFilmList;
    }

    @Override
    public String toString() {
        return "Actor{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", nationality='" + nationality + '\'' +
                ", image='" + image + '\'' +
                ", actorFilmList=" + actorFilmList +
                '}';
    }
}
