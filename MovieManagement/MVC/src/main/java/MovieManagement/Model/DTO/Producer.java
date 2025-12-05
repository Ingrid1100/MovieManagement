package MovieManagement.Model.DTO;

import java.util.List;

public class Producer {
    private int idProducer;
    private String name;
    private String email;
    private List<String> filmList;

    public Producer() {

    }

    public Producer(int idProducer, String name, String email, List<String> filmList) {
        this.idProducer = idProducer;
        this.name = name;
        this.email = email;
        this.filmList = filmList;
    }

    public Producer(String name, String email, List<String> filmList) {
        this.name = name;
        this.email = email;
        this.filmList = filmList;
    }

    public Producer(int idProducer, String name, String email) {
        this.idProducer = idProducer;
        this.name = name;
        this.email = email;
    }
    public Producer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public int getIdProducer() {
        return idProducer;
    }

    public void setIdProducer(int idProducer) {
        this.idProducer = idProducer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getFilmList() {
        return filmList;
    }

    public void setFilmList(List<String> filmList) {
        this.filmList = filmList;
    }

    @Override
    public String toString() {
        return "Producer{" +
                "idProducer=" + idProducer +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", filmList=" + filmList +
                '}';
    }
}
