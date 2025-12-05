package MovieManagement.Controller;

import MovieManagement.Model.DTO.*;
import MovieManagement.Model.Export.ExportFormatCSV;
import MovieManagement.Model.Export.ExportFormatDOC;
import MovieManagement.Model.Export.ExporterFilm;
import MovieManagement.Model.Export.FactoryExporterFilm;
import MovieManagement.Model.Export.ExportFormatJSON;
import MovieManagement.Model.Export.ExportFormatXML;
import MovieManagement.Model.Export.Exporter;
import MovieManagement.Model.Service.*;
import MovieManagement.Model.ViewModel.FilmViewModel;
import MovieManagement.View.FilmView;
import MovieManagement.View.MainView;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilmController {
    private FilmViewModel filmViewModel;
    private FilmView view;
    private ActorFilmService actorFilmService;
    private RegizorService regizorService;
    private ScenaristService scenaristService;
    private ProducerService producerService;
    private FilmService filmService;
    private Map<Integer, String> actorNameMap;
    private Map<Integer, String> regizorNameMap;
    private Map<Integer, String> scenaristNameMap;
    private Map<Integer, String> producerNameMap;

    public FilmController() throws IOException {
        this.filmService = new FilmService();
        this.actorFilmService = new ActorFilmService();
        this.regizorService = new RegizorService();
        this.scenaristService = new ScenaristService();
        this.producerService = new ProducerService();
        this.actorNameMap = filmService.getActorNameMap();
        this.regizorNameMap = filmService.getRegizorNameMap();
        this.scenaristNameMap = filmService.getScenaristNameMap();
        this.producerNameMap = filmService.getProducerNameMap();
        this.filmViewModel = new FilmViewModel(filmService.getAllFilms(), actorNameMap, regizorNameMap, scenaristNameMap, producerNameMap);
        this.view = new FilmView();
        this.filmViewModel.add(view);

        setupListeners();
        loadFilms();
    }

    private void setupListeners() {
        view.getAddButton().addActionListener(e -> {
            try {
                addFilm();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getEditButton().addActionListener(e -> {
            try {
                editFilm();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getDeleteButton().addActionListener(e -> {
            try {
                deleteFilm();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getSearchButton().addActionListener(e -> {
            try {
                searchFilm();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getFilterButton().addActionListener(e -> {
            try {
                filterFilms();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getSaveButton().addActionListener(e -> {
            try {
                saveFilms();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getLogoutButton().addActionListener(e -> handleLogout());
        view.getBackButton().addActionListener(e -> handleBack());
    }

    private void loadFilms() throws IOException {
        List<Film> films = filmService.getAllFilms();
        List<ActorFilm> actorFilms = actorFilmService.getAllActorFilms();
        List<Regizor> regizors = regizorService.getAllRegizors();
        List<Scenarist> scenarists = scenaristService.getAllScenarists();
        List<Producer> producers = producerService.getAllProducers();
        for (Film film : films) {
            if (film.getActors() == null) {
                film.setActors(new ArrayList<>());
            }
            for (ActorFilm actorFilm : actorFilms) {
                if (film.getIdFilm() == actorFilm.getIdFilm()) {
                    film.getActors().add(actorFilm);
                }
            }
            for (Regizor regizor : regizors) {
                if (film.getIdRegizor() == regizor.getIdRegizor()) {
                    film.setIdRegizor(regizor.getIdRegizor());
                }
            }
            for (Scenarist scenarist : scenarists) {
                if (film.getIdScenarist() == scenarist.getIdScenarist()) {
                    film.setIdScenarist(scenarist.getIdScenarist());
                }
            }
            for (Producer producer : producers) {
                if (film.getIdProducer() == producer.getIdProducer()) {
                    film.setIdProducer(producer.getIdProducer());
                }
            }
        }
        filmViewModel.setFilms(films);
    }

    private void addFilm() throws IOException {
        String[] movieTypes = filmService.getAllMovieTypes().toArray(new String[0]);
        String[] categories = filmService.getAllCategories().toArray(new String[0]);
        String[] regizors = regizorService.getAllRegizorNames().toArray(new String[0]);
        String[] scenarists = scenaristService.getAllScenaristNames().toArray(new String[0]);
        String[] producers = producerService.getAllProducerNames().toArray(new String[0]);
        String[] actors = actorNameMap.values().toArray(new String[0]);

        String[] initialValues = {"", "", "", "", "", "", "", "", "", "", ""};
        String[] input = view.showFilmInputDialog("Add Film", initialValues, movieTypes, categories, regizors, scenarists, producers, actors);

        if (input != null) {
            int generatedId = filmService.getAllFilms().stream()
                    .mapToInt(Film::getIdFilm)
                    .max()
                    .orElse(0) + 1;
            try {
                String title = input[0];
                String releaseDateString = input[1];
                String movieType = input[2];
                String category = input[3];
                int regizorId = regizorNameMap.entrySet().stream()
                        .filter(entry -> entry.getValue().equals(input[4]))
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Invalid regizor name: " + input[4]));
                int scenaristId = scenaristNameMap.entrySet().stream()
                        .filter(entry -> entry.getValue().equals(input[5]))
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Invalid scenarist name: " + input[5]));
                int producerId = producerNameMap.entrySet().stream()
                        .filter(entry -> entry.getValue().equals(input[6]))
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Invalid producer name: " + input[6]));
                String[] selectedActors = input[7].split(", ");
                String[] roles = view.getActorTextFieldValues();
                String image1 = input[8];
                String image2 = input[9];
                String image3 = input[10];

                java.sql.Date releaseDate = java.sql.Date.valueOf(releaseDateString);

                Film film = new Film(generatedId, title, releaseDate, movieType, category, regizorId, scenaristId, producerId, image1, image2, image3);
                filmService.addFilm(film);

                for (int i = 0; i < selectedActors.length; i++) {
                    String actorName = selectedActors[i];
                    int actorId = actorNameMap.entrySet().stream()
                            .filter(entry -> entry.getValue().equals(actorName))
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElseThrow(() -> new IllegalArgumentException("Invalid actor name: " + actorName));
                    String role = roles[i];
                    ActorFilm actorFilm = new ActorFilm(actorId, film.getIdFilm(), role);
                    actorFilmService.addActorFilm(actorFilm);
                }

                loadFilms();
            } catch (IllegalArgumentException | IOException e) {
                view.showMessage("Error: " + e.getMessage());
            }
        }
    }

    private void editFilm() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a film to edit.");
            return;
        }
        int filmId = (int) view.getTableModel().getValueAt(selectedRow, 0);
        String currentTitle = (String) view.getTableModel().getValueAt(selectedRow, 1);
        String currentReleaseDate = view.getTableModel().getValueAt(selectedRow, 2).toString();
        String currentMovieType = view.getTableModel().getValueAt(selectedRow, 3).toString();
        String currentCategory = view.getTableModel().getValueAt(selectedRow, 4).toString();
        String currentRegizor = (String) view.getTableModel().getValueAt(selectedRow, 5);
        String currentScenarist = (String) view.getTableModel().getValueAt(selectedRow, 6);
        String currentProducer = (String) view.getTableModel().getValueAt(selectedRow, 7);
        String currentActors = "";
        String currentImage1 = (String) view.getTableModel().getValueAt(selectedRow, 9);
        String currentImage2 = (String) view.getTableModel().getValueAt(selectedRow, 10);
        String currentImage3 = (String) view.getTableModel().getValueAt(selectedRow, 11);
        String[] initialValues = {
                currentTitle, currentReleaseDate, currentMovieType, currentCategory,
                currentRegizor, currentScenarist, currentProducer, currentActors,
                currentImage1, currentImage2, currentImage3
        };
        Object[] input = view.showFilmInputDialog(
                "Edit Film",
                initialValues,
                filmService.getAllMovieTypes().toArray(new String[0]),
                filmService.getAllCategories().toArray(new String[0]),
                regizorService.getAllRegizorNames().toArray(new String[0]),
                scenaristService.getAllScenaristNames().toArray(new String[0]),
                producerService.getAllProducerNames().toArray(new String[0]),
                actorNameMap.values().toArray(new String[0])
        );

        if (input != null) {
            String title = (String) input[0];
            String releaseDateString = (String) input[1];
            String movieType = (String) input[2];
            String category = (String) input[3];
            int regizorId = regizorNameMap.entrySet().stream()
                    .filter(entry -> entry.getValue().equals(input[4]))
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Invalid regizor name: " + input[4]));
            int scenaristId = scenaristNameMap.entrySet().stream()
                    .filter(entry -> entry.getValue().equals(input[5]))
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Invalid scenarist name: " + input[5]));
            int producerId = producerNameMap.entrySet().stream()
                    .filter(entry -> entry.getValue().equals(input[6]))
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Invalid producer name: " + input[6]));
            String image1 = (String) input[7];
            String image2 = (String) input[8];
            String image3 = (String) input[9];
            java.sql.Date releaseDate = java.sql.Date.valueOf(releaseDateString);
            Film film = new Film(filmId, title, releaseDate, movieType, category, regizorId, scenaristId, producerId, image1, image2, image3);
            filmService.updateFilm(film);
            loadFilms();
        }
    }

    private void deleteFilm() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to delete.");
            return;
        }
        int filmId = (int) view.getTableModel().getValueAt(selectedRow, 0);
        int idFilm = (int) view.getTableModel().getValueAt(selectedRow, 0);
        if (view.showConfirmationDialog("Are you sure you want to delete this Film?", "Delete Film")) {
            filmService.deleteFilm(idFilm);
            actorFilmService.deleteActorFilm(idFilm);
            loadFilms();
        }
    }

    private void searchFilm() throws IOException {
        String filmTitle = view.getSearchTextField().getText();
        if (filmTitle.isEmpty()) {
            view.showMessage("Please enter a film title to search.");
            return;
        }
        List<Film> films = filmService.searchFilmByTitle(filmTitle);
        if (films.isEmpty()) {
            view.showMessage("No films found with the title: " + filmTitle);
        } else {
            String[][] tableData = new String[films.size()][4];
            String[] columnNames = {"Title", "Release Date", "Movie Type", "Category"};
            for (int i = 0; i < films.size(); i++) {
                Film film = films.get(i);
                tableData[i][0] = film.getTitle();
                tableData[i][1] = film.getReleaseDate().toString();
                tableData[i][2] = film.getMovieType().name();
                tableData[i][3] = film.getCategory().name();
            }
            view.showTable("Movies featuring " + filmTitle, tableData, columnNames);
        }
    }

    private void filterFilms() throws IOException {
        String[] movieTypes = filmService.getAllMovieTypes().toArray(new String[0]);
        String[] categories = filmService.getAllCategories().toArray(new String[0]);
        String[] filterCriteria = view.showFilterDialog(movieTypes, categories);
        if (filterCriteria == null) {
            return;
        }
        String selectedMovieType = filterCriteria[0];
        String selectedCategory = filterCriteria[1];
        String releaseYear = filterCriteria[2];
        List<Film> filteredFilms = filmService.getFilteredFilms(
                selectedMovieType.isEmpty() ? null : selectedMovieType,
                selectedCategory.isEmpty() ? null : selectedCategory,
                releaseYear.isEmpty() ? null : releaseYear
        );
        if (filteredFilms.isEmpty()) {
            view.showMessage("No movies found matching the selected filters.");
        } else {
            String[][] tableData = new String[filteredFilms.size()][4];
            String[] columnNames = {"Title", "Release Date", "Movie Type", "Category"};
            for (int i = 0; i < filteredFilms.size(); i++) {
                Film film = filteredFilms.get(i);
                tableData[i][0] = film.getTitle();
                tableData[i][1] = film.getReleaseDate().toString();
                tableData[i][2] = film.getMovieType().name();
                tableData[i][3] = film.getCategory().name();
            }
            view.showTable("Filtered Movies", tableData, columnNames);
        }
    }

    private void saveFilms() throws IOException {
        String[] categories = filmService.getAllCategories().toArray(new String[0]);
        String[] filterCriteria = view.showFilterDialogWithFormat(categories);
        if (filterCriteria == null) {
            return;
        }
        String selectedCategory = filterCriteria[0];
        String selectedFormat = filterCriteria[1];
        List<Film> filteredFilms = filmService.getFilteredFilms(
                null,
                selectedCategory.isEmpty() ? null : selectedCategory,
                null
        );
        if (filteredFilms.isEmpty()) {
            view.showMessage("No movies found matching the selected filters.");
            return;
        }
        String[][] tableData = new String[filteredFilms.size()][4];
        String[] columnNames = {"Title", "Release Date", "Movie Type", "Category"};
        for (int i = 0; i < filteredFilms.size(); i++) {
            Film film = filteredFilms.get(i);
            tableData[i][0] = film.getTitle();
            tableData[i][1] = film.getReleaseDate().toString();
            tableData[i][2] = film.getMovieType().name();
            tableData[i][3] = film.getCategory().name();
        }
        view.showTable("Filtered Movies", tableData, columnNames);
        try {
            if ("CSV".equals(selectedFormat)) {
                saveAsCSV(filteredFilms);
            } else if ("DOC".equals(selectedFormat)) {
                saveAsDOC(filteredFilms);
            } else if ("XML".equals(selectedFormat)) {
                saveAsXML(filteredFilms);
            } else if ("JSON".equals(selectedFormat)) {
                saveAsJSON(filteredFilms);
            }
            view.showMessage("Movies saved as " + selectedFormat + " successfully!");
        } catch (Exception e) {
            view.showMessage("Error saving movies: " + e.getMessage());
        }
    }

    private void saveAsCSV(List<Film> films) {
        try {
        	FactoryExporterFilm factory = new FactoryExporterFilm();
        	Exporter exporter = factory.create(new ExportFormatCSV());
        	exporter.exportData(films, "filtered_movies.csv");
            view.showMessage("Movies saved as CSV successfully!");
        } catch (Exception e) {
            view.showMessage("Error saving movies as CSV: " + e.getMessage());
        }
    }

    private void saveAsDOC(List<Film> films) {
        try {
        	FactoryExporterFilm factory = new FactoryExporterFilm();
        	Exporter exporter = factory.create(new ExportFormatDOC());
        	exporter.exportData(films, "filtered_movies.doc");
            view.showMessage("Movies saved as DOC successfully!");
        } catch (Exception e) {
            view.showMessage("Error saving movies as DOC: " + e.getMessage());
        }
    }

    private void saveAsXML(List<Film> films) {
        try {
        	FactoryExporterFilm factory = new FactoryExporterFilm();
        	Exporter exporter = factory.create(new ExportFormatXML());
        	exporter.exportData(films, "filtered_movies.xml");
            view.showMessage("Movies saved as XML successfully!");
        } catch (Exception e) {
            view.showMessage("Error saving movies as XML: " + e.getMessage());
        }
    }

    private void saveAsJSON(List<Film> films) {
        try {
        	FactoryExporterFilm factory = new FactoryExporterFilm();
        	Exporter exporter = factory.create(new ExportFormatJSON());
        	exporter.exportData(films, "filtered_movies.json");
            view.showMessage("Movies saved as JSON successfully!");
        } catch (Exception e) {
            view.showMessage("Error saving movies as JSON: " + e.getMessage());
        }
    }

    private void handleLogout() {
        view.dispose();
        new MainController(new MainView());
    }

    private void handleBack() {
        view.dispose();
        new DistributionController();
    }
}
