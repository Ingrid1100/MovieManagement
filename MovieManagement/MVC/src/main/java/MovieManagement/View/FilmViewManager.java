package MovieManagement.View;

import MovieManagement.Model.DTO.ActorFilm;
import MovieManagement.Model.Observable;
import MovieManagement.Model.Observer;
import MovieManagement.Model.Utils.LanguageManager;
import MovieManagement.Model.ViewModel.FilmViewModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class FilmViewManager extends JFrame implements Observer {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton logoutButton, backButton, filterButton, saveButton, statisticsButton, searchButton;
    private JLabel titleLabel;
    private JTextField searchTextField;

    public FilmViewManager() {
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
        filterButton = new JButton(lang.getString("button.filter"));
        buttonPanel.add(filterButton);
        saveButton = new JButton(lang.getString("button.save"));
        buttonPanel.add(saveButton);
        statisticsButton = new JButton(lang.getString("button.statistics"));
        buttonPanel.add(statisticsButton);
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

    public JButton getStatisticsButton() {
        return statisticsButton;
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

    @Override
    public void update(Observable obs) {
        FilmViewModel viewModel = (FilmViewModel) obs;
        tableModel.setRowCount(0);
        List<Map<String, Object>> films = viewModel.getFilmsAsMaps();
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

    public void showMoviesByCategoryStatistics(Map<String, Long> categoryCounts, long totalMovies) {
        DefaultPieDataset dataset = new DefaultPieDataset();
        for (Map.Entry<String, Long> entry : categoryCounts.entrySet()) {
            String categoryWithPercentage = String.format("%s (%.2f%%)", entry.getKey(), (entry.getValue() * 100.0) / totalMovies);
            dataset.setValue(categoryWithPercentage, entry.getValue());
        }
        JFreeChart chart = ChartFactory.createPieChart(
                LanguageManager.getInstance().getString("dialog.moviesByCategory"),
                dataset,
                true,
                true,
                false
        );
        JFrame frame = new JFrame("Statistics");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(new ChartPanel(chart));
        frame.setVisible(true);
    }
}
