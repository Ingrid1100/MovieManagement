package MovieManagement.Model.DTO;

import java.sql.Date;
import java.util.List;

public class Film {
    private int idFilm;
    private String title;
    private Date releaseDate;
    MovieType movieType;
    Category category;
    private List<ActorFilm> actors;
    private int idRegizor;
    private int idScenarist;
    private int idProducer;
    private String image1;
    private String image2;
    private String image3;

    public Film() {

    }

    public Film(int idFilm, String title, Date releaseDate, MovieType movieType, Category category, List<ActorFilm> actors, int idRegizor, int idScenarist, int idProducer, String image1, String image2, String image3) {
        this.idFilm = idFilm;
        this.title = title;
        this.releaseDate = releaseDate;
        this.movieType = movieType;
        this.category = category;
        this.actors = actors;
        this.idRegizor = idRegizor;
        this.idScenarist = idScenarist;
        this.idProducer = idProducer;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public Film(int idFilm, String title, Date releaseDate, String movieType, String category, int idRegizor, int idScenarist, int idProducer, String image1, String image2, String image3) {
        this.idFilm = idFilm;
        this.title = title;
        this.releaseDate = releaseDate;
        this.movieType = MovieType.valueOf(movieType);
        this.category = Category.valueOf(category);
        this.idRegizor = idRegizor;
        this.idScenarist = idScenarist;
        this.idProducer = idProducer;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public Film(int idFilm, String title, Date releaseDate, MovieType movieType, Category category, int idRegizor, int idScenarist, int idProducer, String image1, String image2, String image3) {
        this.idFilm = idFilm;
        this.title = title;
        this.releaseDate = releaseDate;
        this.movieType = movieType;
        this.category = category;
        this.idRegizor = idRegizor;
        this.idScenarist = idScenarist;
        this.idProducer = idProducer;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public Film(String title, Date releaseDate, MovieType movieType, Category category, List<ActorFilm> actors, int idRegizor, int idScenarist, int idProducer, String image1, String image2, String image3) {
        this.title = title;
        this.releaseDate = releaseDate;
        this.movieType = movieType;
        this.category = category;
        this.actors = actors;
        this.idRegizor = idRegizor;
        this.idScenarist = idScenarist;
        this.idProducer = idProducer;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public int getIdFilm() {
        return idFilm;
    }

    public void setIdFilm(int idFilm) {
        this.idFilm = idFilm;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public MovieType getMovieType() {
        return movieType;
    }

    public void setMovieType(MovieType movieType) {
        this.movieType = movieType;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<ActorFilm> getActors() {
        return actors;
    }

    public void setActors(List<ActorFilm> actors) {
        this.actors = actors;
    }

    public int getIdRegizor() {
        return idRegizor;
    }

    public void setIdRegizor(int idRegizor) {
        this.idRegizor = idRegizor;
    }

    public int getIdScenarist() {
        return idScenarist;
    }

    public void setIdScenarist(int idScenarist) {
        this.idScenarist = idScenarist;
    }

    public int getIdProducer() {
        return idProducer;
    }

    public void setIdProducer(int idProducer) {
        this.idProducer = idProducer;
    }

    public String getImage1() {
        return image1;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public String getImage3() {
        return image3;
    }

    public void setImage3(String image3) {
        this.image3 = image3;
    }

    @Override
    public String toString() {
        return "Film{" +
                "idFilm='" + idFilm + '\'' +
                ", title='" + title + '\'' +
                ", releaseDate=" + releaseDate +
                ", movieType=" + movieType +
                ", category=" + category +
                ", actors=" + actors +
                ", idRegizor=" + idRegizor +
                ", idScenarist=" + idScenarist +
                ", idProducer=" + idProducer +
                ", image1='" + image1 + '\'' +
                ", image2='" + image2 + '\'' +
                ", image3='" + image3 + '\'' +
                '}';
    }
}
