package MovieManagement.Model.DTO;

import java.sql.Date;
import java.util.List;

public class Regizor {
    private int idRegizor;
    private String name;
    private Date birthDate;
    private String nationality;
    private String image;
    private List<String> filmList;

    public Regizor() {

    }

    public Regizor(int idRegizor, String name, Date birthDate, String nationality, String image, List<String> filmList) {
        this.idRegizor = idRegizor;
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
        this.filmList = filmList;
    }

    public Regizor(int idRegizor, String name, Date birthDate, String nationality, String image) {
        this.idRegizor = idRegizor;
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
    }

    public Regizor(String name, Date birthDate, String nationality, String image, List<String> filmList) {
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
        this.filmList = filmList;
    }

    public Regizor(String name, Date birthDate, String nationality, String image) {
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.image = image;
    }

    public int getIdRegizor() {
        return idRegizor;
    }

    public void setIdRegizor(int idRegizor) {
        this.idRegizor = idRegizor;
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

    public List<String> getFilmList() {
        return filmList;
    }

    public void setFilmList(List<String> filmList) {
        this.filmList = filmList;
    }

    @Override
    public String toString() {
        return "Regizor{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", nationality='" + nationality + '\'' +
                ", image='" + image + '\'' +
                ", filmList=" + filmList +
                '}';
    }
}
