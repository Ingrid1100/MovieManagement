package MovieManagement.Controller;

import MovieManagement.Model.DTO.Actor;
import MovieManagement.Model.DTO.Scenarist;
import MovieManagement.Model.Service.ScenaristService;
import MovieManagement.Model.ViewModel.ScenaristViewModel;
import MovieManagement.View.DistributionView;
import MovieManagement.View.MainView;
import MovieManagement.View.ScenaristView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ScenaristController {
    private ScenaristViewModel viewModel;
    private ScenaristService scenaristService;
    private ScenaristView view;
    private Map<Integer, String> movieNameMap;

    public ScenaristController() throws IOException {
        this.scenaristService = new ScenaristService();
        this.movieNameMap = scenaristService.getMovieNameMap();
        this.viewModel = new ScenaristViewModel(scenaristService.getAllScenarists(), movieNameMap);
        this.view = new ScenaristView();
        this.viewModel.add(view);

        setupListeners();
        loadScenarists();
    }

    private void setupListeners() {
        view.getAddButton().addActionListener(e -> {
            try {
                addScenarist();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getEditButton().addActionListener(e -> {
            try {
                editScenarist();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getDeleteButton().addActionListener(e -> {
            try {
                deleteScenarist();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getLogoutButton().addActionListener(e -> handleLogout());
        view.getBackButton().addActionListener(e -> handleBack());
    }

    private void loadScenarists() throws IOException {
        List<Scenarist> scenarists = scenaristService.getAllScenarists();
        for (Scenarist scenarist : scenarists) {
            if (scenarist.getFilmList() == null) {
                scenarist.setFilmList(new ArrayList<>());
            }
            List<String> writtenMovies = scenaristService.getMoviesByScenaristId(scenarist.getIdScenarist());
            scenarist.getFilmList().addAll(writtenMovies);
        }
        viewModel.setScenarists(scenarists);
    }

    private void addScenarist() throws IOException {
        Object[] input = view.showScenaristInputDialog("Add Scenarist", new String[]{"", "", "", ""});
        if (input != null) {
            int generatedId = scenaristService.getAllScenarists().stream()
                    .mapToInt(Scenarist::getIdScenarist)
                    .max()
                    .orElse(0) + 1;
            String name = (String) input[0];
            String birthDateString = (String) input[1];
            String nationality = (String) input[2];
            String image = (String) input[3];
            java.sql.Date birthDate;
            try {
                birthDate = java.sql.Date.valueOf(birthDateString);
            } catch (IllegalArgumentException e) {
                view.showMessage("Invalid date format. Please use yyyy-MM-dd.");
                return;
            }
            List<String> filmList = new ArrayList<>();
            Scenarist scenarist = new Scenarist(generatedId, name, birthDate, nationality, image, filmList);
            scenaristService.addScenarist(scenarist);
            loadScenarists();
        }
    }

    private void editScenarist() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to edit.");
            return;
        }
        int idScenarist = (int) view.getTableModel().getValueAt(selectedRow, 0);
        String currentName = (String) view.getTableModel().getValueAt(selectedRow, 1);
        String currentBirthDate = view.getTableModel().getValueAt(selectedRow, 2).toString();
        String currentNationality = (String) view.getTableModel().getValueAt(selectedRow, 3);
        String currentImage = (String) view.getTableModel().getValueAt(selectedRow, 4);
        Object[] input = view.showScenaristInputDialog("Edit Scenarist", new String[]{currentName, currentBirthDate, currentNationality, currentImage});
        if (input != null) {
            String name = (String) input[0];
            String birthDateString = (String) input[1];
            String nationality = (String) input[2];
            String image = (String) input[3];
            java.sql.Date birthDate;
            try {
                birthDate = java.sql.Date.valueOf(birthDateString);
            } catch (IllegalArgumentException e) {
                view.showMessage("Invalid date format. Please use yyyy-MM-dd.");
                return;
            }
            Scenarist scenarist = new Scenarist(idScenarist, name, birthDate, nationality, image, new ArrayList<>());
            scenaristService.updateScenarist(scenarist);
            loadScenarists();
        }
    }

    private void deleteScenarist() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to delete.");
            return;
        }
        int idScenarist = (int) view.getTableModel().getValueAt(selectedRow, 0);
        if (view.showConfirmationDialog("Are you sure you want to delete this scenarist?", "Delete scenarist")) {
            scenaristService.deleteScenarist(idScenarist);
            loadScenarists();
        }
    }

    private void handleLogout() {
        view.dispose();
        new MainController(new MainView());
    }

    private void handleBack() {
        view.dispose();
        new DistributionView();
    }
}