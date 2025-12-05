package MovieManagement.View;

import MovieManagement.Model.DTO.ActorFilm;
import MovieManagement.Model.Observable;
import MovieManagement.Model.Observer;
import MovieManagement.Model.Utils.LanguageManager;
import MovieManagement.Model.ViewModel.FilmViewModel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

public class FilmView extends JFrame implements Observer {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton, logoutButton, backButton, filterButton, saveButton, searchButton;
    private JLabel titleLabel;
    private JTextField searchTextField;
    private JTextField[] actorTextFields;
    private JCheckBox[] actorCheckBoxes;

    public FilmView() {
        setupUI();
        LanguageManager.getInstance().addObserver(this::updateTexts);
    }

    private void setupUI() {
        LanguageManager lang = LanguageManager.getInstance();

        setTitle(lang.getString("film.operations"));
        setSize(1600, 700);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        titleLabel = new JLabel(lang.getString("film.operations"), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.CENTER);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchTextField = new JTextField(30);
        searchButton = new JButton(lang.getString("button.search"));
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchTextField);
        searchPanel.add(searchButton);
        add(searchPanel, BorderLayout.NORTH);

        String[] columnNames = {
                lang.getString("column.id"),
                lang.getString("column.title"),
                lang.getString("column.releaseDate"),
                lang.getString("column.movieType"),
                lang.getString("column.category"),
                lang.getString("column.actors"),
                lang.getString("column.scenarist"),
                lang.getString("column.regizor"),
                lang.getString("column.producer"),
                lang.getString("column.image1"),
                lang.getString("column.image2"),
                lang.getString("column.image3")
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setRowHeight(120);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        setupImageRenderer();

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        addButton = new JButton(lang.getString("button.add"));
        buttonPanel.add(addButton);
        editButton = new JButton(lang.getString("button.edit"));
        buttonPanel.add(editButton);
        deleteButton = new JButton(lang.getString("button.delete"));
        buttonPanel.add(deleteButton);
        filterButton = new JButton(lang.getString("button.filter"));
        buttonPanel.add(filterButton);
        saveButton = new JButton(lang.getString("button.save"));
        buttonPanel.add(saveButton);
        logoutButton = new JButton(lang.getString("button.logout"));
        buttonPanel.add(logoutButton);
        backButton = new JButton(lang.getString("button.back"));
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getFilterButton() {
        return filterButton;
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public JLabel getTitleLabel() {
        return titleLabel;
    }

    public JTextField getSearchTextField() {
        return searchTextField;
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public boolean showConfirmationDialog(String message, String title) {
        int option = JOptionPane.showConfirmDialog(this, message, title, JOptionPane.YES_NO_OPTION);
        return option == JOptionPane.YES_OPTION;
    }

    private void updateTexts() {
        LanguageManager lang = LanguageManager.getInstance();
        setTitle(lang.getString("actor.operations"));
        titleLabel.setText(lang.getString("actor.operations"));
    }

    public void showTable(String title, String[][] data, String[] columnNames) {
        JDialog dialog = new JDialog();
        dialog.setTitle(title);
        dialog.setSize(800, 600);
        dialog.setLocationRelativeTo(null);
        JTable table = new JTable(data, columnNames);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }

    public String[] showFilterDialog(String[] movieTypes, String[] categories) {
        String[] movieTypesWithEmpty = new String[movieTypes.length + 1];
        String[] categoriesWithEmpty = new String[categories.length + 1];
        movieTypesWithEmpty[0] = "";
        categoriesWithEmpty[0] = "";
        System.arraycopy(movieTypes, 0, movieTypesWithEmpty, 1, movieTypes.length);
        System.arraycopy(categories, 0, categoriesWithEmpty, 1, categories.length);
        JComboBox<String> movieTypeComboBox = new JComboBox<>(movieTypesWithEmpty);
        JComboBox<String> categoryComboBox = new JComboBox<>(categoriesWithEmpty);
        JTextField releaseYearField = new JTextField();
        Object[] message = {
                LanguageManager.getInstance().getString("column.movieType"), movieTypeComboBox,
                LanguageManager.getInstance().getString("label.category"), categoryComboBox,
                LanguageManager.getInstance().getString("column.releaseDate"), releaseYearField
        };
        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                LanguageManager.getInstance().getString("dialog.filterMovies"),
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
        if (option == JOptionPane.OK_OPTION) {
            String selectedMovieType = (String) movieTypeComboBox.getSelectedItem();
            String selectedCategory = (String) categoryComboBox.getSelectedItem();
            String releaseYear = releaseYearField.getText().trim();
            return new String[]{selectedMovieType, selectedCategory, releaseYear};
        }
        return null;
    }

    public String[] showFilmInputDialog(String title, String[] initialValues, String[] movieTypes, String[] categories, String[] regizors, String[] scenarists, String[] producers, String[] actors) {
        JTextField titleField = new JTextField(initialValues[0]);
        JTextField releaseDateField = new JTextField(initialValues[1]);
        JComboBox<String> movieTypeComboBox = new JComboBox<>(movieTypes);
        movieTypeComboBox.setSelectedItem(initialValues[2]);
        JComboBox<String> categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.setSelectedItem(initialValues[3]);
        JComboBox<String> regizorComboBox = new JComboBox<>(regizors);
        regizorComboBox.setSelectedItem(initialValues[4]);
        JComboBox<String> scenaristComboBox = new JComboBox<>(scenarists);
        scenaristComboBox.setSelectedItem(initialValues[5]);
        JComboBox<String> producerComboBox = new JComboBox<>(producers);
        producerComboBox.setSelectedItem(initialValues[6]);
        JPanel actorPanel = new JPanel();
        int columns = 3;
        int rows = (int) Math.ceil((double) actors.length / columns);
        actorPanel.setLayout(new GridLayout(rows, columns, 5, 5));
        this.actorCheckBoxes = new JCheckBox[actors.length];
        this.actorTextFields = new JTextField[actors.length];
        for (int i = 0; i < actors.length; i++) {
            JPanel actorRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
            actorCheckBoxes[i] = new JCheckBox(actors[i]);
            actorTextFields[i] = new JTextField(10);
            actorRowPanel.add(actorCheckBoxes[i]);
            actorRowPanel.add(actorTextFields[i]);
            actorPanel.add(actorRowPanel);
        }
        JScrollPane scrollableActorPanel = new JScrollPane(actorPanel);
        scrollableActorPanel.setPreferredSize(new Dimension(300, 500));
        JTextField image1Field = new JTextField(initialValues[8]);
        JTextField image2Field = new JTextField(initialValues[9]);
        JTextField image3Field = new JTextField(initialValues[10]);
        Object[] message = {
                LanguageManager.getInstance().getString("column.title"), titleField,
                LanguageManager.getInstance().getString("column.releaseDate"), releaseDateField,
                LanguageManager.getInstance().getString("column.movieType"), movieTypeComboBox,
                LanguageManager.getInstance().getString("column.category"), categoryComboBox,
                LanguageManager.getInstance().getString("column.regizor"), regizorComboBox,
                LanguageManager.getInstance().getString("column.scenarist"), scenaristComboBox,
                LanguageManager.getInstance().getString("column.producer"), producerComboBox,
                LanguageManager.getInstance().getString("column.actors"), new JScrollPane(actorPanel),
                LanguageManager.getInstance().getString("column.image1"), image1Field,
                LanguageManager.getInstance().getString("column.image2"), image2Field,
                LanguageManager.getInstance().getString("column.image3"), image3Field
        };
        JOptionPane optionPane = new JOptionPane(message, JOptionPane.PLAIN_MESSAGE, JOptionPane.OK_CANCEL_OPTION);
        JDialog dialog = optionPane.createDialog(this, title);
        dialog.setSize(1000, 800);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        Object optionValue = optionPane.getValue();
        if (!(optionValue instanceof Integer) || (int) optionValue != JOptionPane.OK_OPTION) {
            return null;
        }
        StringBuilder selectedActors = new StringBuilder();
        for (JCheckBox checkBox : actorCheckBoxes) {
            if (checkBox.isSelected()) {
                if (!selectedActors.isEmpty()) {
                    selectedActors.append(", ");
                }
                selectedActors.append(checkBox.getText());
            }
        }
        return new String[]{
                titleField.getText(),
                releaseDateField.getText(),
                Objects.requireNonNull(movieTypeComboBox.getSelectedItem()).toString(),
                Objects.requireNonNull(categoryComboBox.getSelectedItem()).toString(),
                Objects.requireNonNull(regizorComboBox.getSelectedItem()).toString(),
                Objects.requireNonNull(scenaristComboBox.getSelectedItem()).toString(),
                Objects.requireNonNull(producerComboBox.getSelectedItem()).toString(),
                selectedActors.toString(),
                image1Field.getText(),
                image2Field.getText(),
                image3Field.getText()
        };
    }

    @Override
    public void update(Observable obs) {
        FilmViewModel viewModel = (FilmViewModel) obs;
        tableModel.setRowCount(0);
        List<Map<String, Object>> films = viewModel.getFilmsAsMaps();
        System.out.println("Films: " + films);
        for (Map<String, Object> film : films) {
            List<ActorFilm> actorFilmList = (List<ActorFilm>) film.get("actors");
            StringBuilder actorsHtml = new StringBuilder("<html>");
            if (actorFilmList != null) {
                for (ActorFilm actorFilm : actorFilmList) {
                    String actorName = viewModel.getActorNameById(actorFilm.getIdActor());
                    if (actorName != null) {
                        actorsHtml.append(actorName).append("<br>");
                    }
                }
                actorsHtml.append("</html>");
            } else {
                actorsHtml = new StringBuilder("No actors available");
            }

            String regizorName = viewModel.getRegizorNameById((Integer) film.get("idRegizor"));
            String scenaristName = viewModel.getScenaristNameById((Integer) film.get("idScenarist"));
            String producerName = viewModel.getProducerNameById((Integer) film.get("idProducer"));

            tableModel.addRow(new Object[]{
                    film.get("idFilm"),
                    film.get("title"),
                    film.get("releaseDate"),
                    film.get("movieType"),
                    film.get("category"),
                    regizorName != null ? regizorName : "Unknown",
                    scenaristName != null ? scenaristName : "Unknown",
                    producerName != null ? producerName : "Unknown",
                    actorsHtml.toString(),
                    "Loading...",
                    "Loading...",
                    "Loading..."
            });
        }
        loadImagesInBackground(films, tableModel);
    }

    public String[] showFilterDialogWithFormat(String[] categories) {
        String[] categoriesWithEmpty = new String[categories.length + 1];
        categoriesWithEmpty[0] = "";
        System.arraycopy(categories, 0, categoriesWithEmpty, 1, categories.length);
        JComboBox<String> categoryComboBox = new JComboBox<>(categoriesWithEmpty);
        JComboBox<String> formatComboBox = new JComboBox<>(new String[]{"CSV", "DOC", "XML", "JSON"});
        Object[] message = {
                LanguageManager.getInstance().getString("label.category"), categoryComboBox,
                LanguageManager.getInstance().getString("label.saveFormat"), formatComboBox,
        };
        int option = JOptionPane.showConfirmDialog(this, message, LanguageManager.getInstance().getString("dialog.filterMovies"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option == JOptionPane.OK_OPTION) {
            String selectedCategory = (String) categoryComboBox.getSelectedItem();
            String selectedFormat = (String) formatComboBox.getSelectedItem();
            return new String[]{selectedCategory, selectedFormat};
        }
        return null;
    }

    private void loadImagesInBackground(List<Map<String, Object>> films, DefaultTableModel model) {
        SwingWorker<Object[][], Void> worker = new SwingWorker<>() {
            @Override
            protected Object[][] doInBackground() throws Exception {
                Object[][] data = new Object[films.size()][12];
                for (int i = 0; i < films.size(); i++) {
                    Map<String, Object> film = films.get(i);
                    data[i][9] = toImageIcon((String) film.get("image1"));
                    data[i][10] = toImageIcon((String) film.get("image2"));
                    data[i][11] = toImageIcon((String) film.get("image3"));
                }
                return data;
            }
            @Override
            protected void done() {
                try {
                    Object[][] data = get();
                    while (model.getRowCount() < films.size()) {
                        model.addRow(new Object[model.getColumnCount()]);
                    }
                    for (int i = 0; i < films.size(); i++) {
                        model.setValueAt(data[i][9], i, 9);
                        model.setValueAt(data[i][10], i, 10);
                        model.setValueAt(data[i][11], i, 11);
                    }
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                }
            }
        };
        worker.execute();
    }

    private ImageIcon toImageIcon(String path) {
        try {
            ImageIcon originalIcon = new ImageIcon(new URL(path));
            Image scaledImage = originalIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } catch (Exception e) {
            return null;
        }
    }

    private void setupImageRenderer() {
        DefaultTableCellRenderer imageRenderer = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof ImageIcon) {
                    setIcon((ImageIcon) value);
                    setText(null);
                } else {
                    setIcon(null);
                    super.setValue(value);
                }
            }
        };
        table.getColumnModel().getColumn(9).setCellRenderer(imageRenderer);
        table.getColumnModel().getColumn(10).setCellRenderer(imageRenderer);
        table.getColumnModel().getColumn(11).setCellRenderer(imageRenderer);
    }

    public String[] getActorTextFieldValues() {
        String[] values = new String[actorTextFields.length];
        for (int i = 0; i < actorTextFields.length; i++) {
            values[i] = actorTextFields[i].getText();
        }
        return values;
    }
}