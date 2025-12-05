package MovieManagement.View;

import MovieManagement.Model.Utils.LanguageManager;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JComboBox<String> languageSelector;

    public MainView() {
        setupUI();
    }

    private void setupUI() {
        LanguageManager lang = LanguageManager.getInstance();

        setTitle(lang.getString("main.title"));
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setLocationRelativeTo(null);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel emailLabel = new JLabel(lang.getString("login.email"));
        emailField = new JTextField(20);
        JLabel passwordLabel = new JLabel(lang.getString("login.password"));
        passwordField = new JPasswordField(20);
        loginButton = new JButton(lang.getString("login.button"));

        add(emailLabel, gbc);
        add(emailField, gbc);
        add(passwordLabel, gbc);
        add(passwordField, gbc);
        add(loginButton, gbc);

        languageSelector = new JComboBox<>(new String[]{"English", "Română", "Magyar"});
        languageSelector.addActionListener(e -> {
            String selectedLanguage = switch (languageSelector.getSelectedIndex()) {
                case 1 -> "ro";
                case 2 -> "hu";
                default -> "en";
            };
            lang.setLanguage(selectedLanguage);
            updateTexts();
        });
        add(languageSelector, gbc);

        setVisible(true);
    }

    private void updateTexts() {
        LanguageManager lang = LanguageManager.getInstance();
        setTitle(lang.getString("login.title"));
        ((JLabel) getContentPane().getComponent(0)).setText(lang.getString("login.email"));
        ((JLabel) getContentPane().getComponent(2)).setText(lang.getString("login.password"));
        loginButton.setText(lang.getString("login.button"));
    }

    public JTextField getEmailField() {
        return emailField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}