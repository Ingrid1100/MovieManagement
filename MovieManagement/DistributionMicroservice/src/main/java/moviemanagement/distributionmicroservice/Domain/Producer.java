package moviemanagement.distributionmicroservice.Domain;

import jakarta.persistence.*;

@Entity
@Table(name = "Producer")
public class Producer {

    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducer;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    public Producer() {

    }

    public Producer(int idProducer, String name, String email) {
        this.idProducer = idProducer;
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
}
