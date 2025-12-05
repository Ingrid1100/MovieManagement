package moviemanagement.distributionmicroservice.Domain;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "Regizor")
public class Regizor {

    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idRegizor;

    @Column(name = "name")
    private String name;

    @Column(name = "birthDate")
    private Date birthDate;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "image")
    private String image;

    public Regizor() {

    }

    public Regizor(int idRegizor, String name, Date birthDate, String nationality, String image) {
        this.idRegizor = idRegizor;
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

    @Override
    public String toString() {
        return "Regizor{" +
                "name='" + name + '\'' +
                "birthDate='" + birthDate + '\'' +
                "nationality='" + nationality + '\'' +
                "image='" + image + '\'' +
                '}';
    }
}