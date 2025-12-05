package MovieManagement.View;

import MovieManagement.Model.Utils.LanguageManager;

import javax.swing.*;
import java.awt.*;

public class DistributionView extends JFrame {
    private JButton actorOperationsButton;
    private JButton regizorOperationsButton;
    private JButton scenaristOperationsButton;
    private JButton producerOperationsButton;
    private JButton movieOperationsButton;
    private JButton logoutButton;

    public DistributionView() {
        setupUI();
    }

    private void setupUI() {
        LanguageManager lang = LanguageManager.getInstance();

        setTitle(lang.getString("main.title"));
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setLocationRelativeTo(null);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.anchor = GridBagConstraints.CENTER;

        actorOperationsButton = createStyledButton(lang.getString("actor.operations"));
        regizorOperationsButton = createStyledButton(lang.getString("regizor.operations"));
        scenaristOperationsButton = createStyledButton(lang.getString("scenarist.operations"));
        producerOperationsButton = createStyledButton(lang.getString("producer.operations"));
        movieOperationsButton = createStyledButton(lang.getString("movieM.operations"));
        logoutButton = createStyledButton(lang.getString("button.logout"));

        add(actorOperationsButton, gbc);
        add(regizorOperationsButton, gbc);
        add(scenaristOperationsButton, gbc);
        add(producerOperationsButton, gbc);
        add(movieOperationsButton, gbc);

        setVisible(true);
    }

    public JButton getActorOperationsButton() {
        return actorOperationsButton;
    }

    public JButton getRegizorOperationsButton() {
        return regizorOperationsButton;
    }

    public JButton getScenaristOperationsButton() {
        return scenaristOperationsButton;
    }

    public JButton getProducerOperationsButton() {
        return producerOperationsButton;
    }

    public JButton getMovieOperationsButton() {
        return movieOperationsButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setBackground(new Color(13, 145, 250));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(400, 70));
        return button;
    }
}