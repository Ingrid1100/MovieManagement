package MovieManagement.Controller;

import MovieManagement.Model.DTO.Actor;
import MovieManagement.Model.DTO.Regizor;
import MovieManagement.Model.Service.RegizorService;
import MovieManagement.Model.ViewModel.RegizorViewModel;
import MovieManagement.View.DistributionView;
import MovieManagement.View.MainView;
import MovieManagement.View.RegizorView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RegizorController {
    private RegizorViewModel viewModel;
    private RegizorService regizorService;
    private RegizorView view;
    private Map<Integer, String> movieNameMap;

    public RegizorController() throws IOException {
        this.regizorService = new RegizorService();
        this.movieNameMap = regizorService.getMovieNameMap();
        this.viewModel = new RegizorViewModel(regizorService.getAllRegizors(), movieNameMap);
        this.view = new RegizorView();
        this.viewModel.add(view);

        setupListeners();
        loadRegizors();
    }

    private void setupListeners() {
        view.getAddButton().addActionListener(e -> {
            try {
                addRegizor();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getEditButton().addActionListener(e -> {
            try {
                editRegizor();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getDeleteButton().addActionListener(e -> {
            try {
                deleteRegizor();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getLogoutButton().addActionListener(e -> handleLogout());
        view.getBackButton().addActionListener(e -> handleBack());
    }

    private void loadRegizors() throws IOException {
        List<Regizor> regizors = regizorService.getAllRegizors();
        for (Regizor regizor : regizors) {
            if (regizor.getFilmList() == null) {
                regizor.setFilmList(new ArrayList<>());
            }
            List<String> directedMovies = regizorService.getMoviesByRegizorId(regizor.getIdRegizor());
            regizor.getFilmList().addAll(directedMovies);
        }
        viewModel.setRegizors(regizors);
    }

    private void addRegizor() throws IOException {
        Object[] input = view.showRegizorInputDialog("Add Regizor", new String[]{"", "", "", ""});
        if (input != null) {
            int generatedId = regizorService.getAllRegizors().stream()
                    .mapToInt(Regizor::getIdRegizor)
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
            Regizor regizor = new Regizor(generatedId, name, birthDate, nationality, image, filmList);
            regizorService.addRegizor(regizor);
            loadRegizors();
        }
    }

    private void editRegizor() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to edit.");
            return;
        }
        int idRegizor = (int) view.getTableModel().getValueAt(selectedRow, 0);
        String currentName = (String) view.getTableModel().getValueAt(selectedRow, 1);
        String currentBirthDate = view.getTableModel().getValueAt(selectedRow, 2).toString();
        String currentNationality = (String) view.getTableModel().getValueAt(selectedRow, 3);
        String currentImage = (String) view.getTableModel().getValueAt(selectedRow, 4);
        Object[] input = view.showRegizorInputDialog("Edit Regizor", new String[]{currentName, currentBirthDate, currentNationality, currentImage});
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
            Regizor regizor = new Regizor(idRegizor, name, birthDate, nationality, image, new ArrayList<>());
            regizorService.updateRegizor(regizor);
            loadRegizors();
        }
    }

    private void deleteRegizor() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to delete.");
            return;
        }
        int idRegizor = (int) view.getTableModel().getValueAt(selectedRow, 0);
        if (view.showConfirmationDialog("Are you sure you want to delete this regizor?", "Delete regizor")) {
            regizorService.deleteRegizor(idRegizor);
            loadRegizors();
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
