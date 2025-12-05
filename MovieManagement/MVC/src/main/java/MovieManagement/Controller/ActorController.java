package MovieManagement.Controller;

import MovieManagement.Model.DTO.Actor;
import MovieManagement.Model.DTO.ActorFilm;
import MovieManagement.Model.Service.ActorFilmService;
import MovieManagement.Model.Service.ActorService;
import MovieManagement.Model.ViewModel.ActorViewModel;
import MovieManagement.View.ActorView;
import MovieManagement.View.MainView;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ActorController {
    private ActorViewModel viewModel;
    private ActorService actorService;
    private ActorFilmService actorFilmService;
    private ActorView view;
    private Map<Integer, String> movieNameMap;

    public ActorController() throws IOException {
        this.actorService = new ActorService();
        this.actorFilmService = new ActorFilmService();
        this.movieNameMap = actorFilmService.getMovieNameMap();
        this.viewModel = new ActorViewModel(actorService.getAllActors(), movieNameMap);
        this.view = new ActorView();
        this.viewModel.add(view);

        setupListeners();
        loadActors();
    }

    private void setupListeners() {
        view.getAddButton().addActionListener(e -> {
            try {
                addActor();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getEditButton().addActionListener(e -> {
            try {
                editActor();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getDeleteButton().addActionListener(e -> {
            try {
                deleteActor();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getLogoutButton().addActionListener(e -> handleLogout());
        view.getBackButton().addActionListener(e -> handleBack());
    }

    private void loadActors() throws IOException {
        List<Actor> actors = actorService.getAllActors();
        List<ActorFilm> actorFilms = actorFilmService.getAllActorFilms();
        for (Actor actor : actors) {
            if (actor.getActorFilmList() == null) {
                actor.setActorFilmList(new ArrayList<>());
            }
            for (ActorFilm actorFilm : actorFilms) {
                if (actor.getIdActor() == actorFilm.getIdActor()) {
                    actor.getActorFilmList().add(actorFilm);
                }
            }
        }
        viewModel.setActors(actors);
    }

    private void addActor() throws Exception {
        String[] initialValues = {"", "", "", ""};
        String[] allMovies = movieNameMap.values().toArray(new String[0]);
        Object[] input = view.showActorInputDialog("Add Actor", initialValues, allMovies);
        if (input != null) {
            int generatedId = actorService.getAllActors().stream()
                    .mapToInt(Actor::getIdActor)
                    .max()
                    .orElse(0) + 1;
            String name = (String) input[0];
            String birthDateString = (String) input[1];
            String nationality = (String) input[2];
            String image = (String) input[3];
            String[] selectedMovies = (String[]) input[4];
            String[] roles = (String[]) input[5];
            Date birthDate;
            try {
                birthDate = Date.valueOf(birthDateString);
            } catch (IllegalArgumentException e) {
                view.showMessage("Invalid date format. Please use yyyy-MM-dd.");
                return;
            }
            Actor actor = new Actor(generatedId, name, birthDate, nationality, image);
            actorService.addActor(actor);
            for (int i = 0; i < selectedMovies.length; i++) {
                int finalI = i;
                int movieId = movieNameMap.entrySet().stream()
                        .filter(entry -> entry.getValue().equals(selectedMovies[finalI]))
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Invalid movie name: " + selectedMovies[finalI]));
                ActorFilm actorFilm = new ActorFilm(actor.getIdActor(), movieId, roles[i]);
                actorFilmService.addActorFilm(actorFilm);
            }
            loadActors();
        }
    }

    private void editActor() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to edit.");
            return;
        }
        int idActor = (int) view.getTableModel().getValueAt(selectedRow, 0);
        String currentName = (String) view.getTableModel().getValueAt(selectedRow, 1);
        String currentBirthDate = view.getTableModel().getValueAt(selectedRow, 2).toString();
        String currentNationality = (String) view.getTableModel().getValueAt(selectedRow, 3);
        String currentImage = (String) view.getTableModel().getValueAt(selectedRow, 4);
        String[] allMovies = movieNameMap.values().toArray(new String[0]);
        Object[] input = view.showActorInputDialog("Edit Actor", new String[]{currentName, currentBirthDate, currentNationality, currentImage}, allMovies);
        if (input != null) {
            String name = (String) input[0];
            String birthDateString = (String) input[1];
            String nationality = (String) input[2];
            String image = (String) input[3];
            String[] selectedMovies = (String[]) input[4];
            String[] roles = (String[]) input[5];
            Date birthDate;
            try {
                birthDate = Date.valueOf(birthDateString);
            } catch (IllegalArgumentException e) {
                view.showMessage("Invalid date format. Please use yyyy-MM-dd.");
                return;
            }
            Actor actor = new Actor(idActor, name, birthDate, nationality, image);
            actorService.updateActor(actor);
            actorFilmService.deleteActorFilm(idActor);
            for (int i = 0; i < selectedMovies.length; i++) {
                int finalI = i;
                int movieId = movieNameMap.entrySet().stream()
                        .filter(entry -> entry.getValue().equals(selectedMovies[finalI]))
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Invalid movie name: " + selectedMovies[finalI]));
                ActorFilm actorFilm = new ActorFilm(actor.getIdActor(), movieId, roles[i]);
                actorFilmService.addActorFilm(actorFilm);
            }
            loadActors();
        }
    }

    private void deleteActor() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to delete.");
            return;
        }
        int idActor = (int) view.getTableModel().getValueAt(selectedRow, 0);
        if (view.showConfirmationDialog("Are you sure you want to delete this actor?", "Delete actor")) {
            actorService.deleteActor(idActor);
            actorFilmService.deleteActorFilm(idActor);
            loadActors();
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
