package fr.tse.fise2.ui;

import fr.tse.fise2.db.DatabaseManager;
import fr.tse.fise2.model.User;
import fr.tse.fise2.ui.HomePage;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class LoginFrame extends JFrame {
    private final CardLayout cardLayout;
    private final JPanel cards;
    private final DatabaseManager dbManager;
    private HomePage homePage;
    public static User loggedInUser;

    // Composants Login
    private JTextField loginUsernameField;
    private JPasswordField loginPasswordField;
    private JLabel loginMessageLabel;

    // Composants Register
    private JTextField registerUsernameField;
    private JPasswordField registerPasswordField;
    private JPasswordField confirmPasswordField;
    private JLabel registerMessageLabel;

    public LoginFrame(HomePage homePage) {
        setTitle("ComicVerse - Connexion/Inscription");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        this.homePage = homePage;
        dbManager = new DatabaseManager();
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Création des panneaux
        cards.add(createLoginPanel(), "login");
        cards.add(createRegisterPanel(), "register");
        add(cards);

        // Afficher le login par défaut
        cardLayout.show(cards, "login");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        loginUsernameField = new JTextField(20);
        loginPasswordField = new JPasswordField(20);
        loginMessageLabel = new JLabel(" ");
        loginMessageLabel.setForeground(Color.RED);

        JButton loginButton = new JButton("Se connecter");
        JButton showRegisterButton = new JButton("Créer un compte");

        // Ajout des composants
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nom d'utilisateur:"), gbc);

        gbc.gridx = 1;
        panel.add(loginUsernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Mot de passe:"), gbc);

        gbc.gridx = 1;
        panel.add(loginPasswordField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(loginButton, gbc);

        gbc.gridx = 1;
        panel.add(showRegisterButton, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(loginMessageLabel, gbc);

        loginButton.addActionListener(e -> handleLogin());
        showRegisterButton.addActionListener(e -> cardLayout.show(cards, "register"));

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        registerUsernameField = new JTextField(20);
        registerPasswordField = new JPasswordField(20);
        confirmPasswordField = new JPasswordField(20);
        registerMessageLabel = new JLabel(" ");
        registerMessageLabel.setForeground(Color.RED);

        JButton registerButton = new JButton("S'inscrire");
        JButton backToLoginButton = new JButton("Retour à la connexion");

        // Ajout des composants
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nom d'utilisateur:"), gbc);

        gbc.gridx = 1;
        panel.add(registerUsernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Mot de passe:"), gbc);

        gbc.gridx = 1;
        panel.add(registerPasswordField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Confirmer le mot de passe:"), gbc);

        gbc.gridx = 1;
        panel.add(confirmPasswordField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(registerButton, gbc);

        gbc.gridx = 1;
        panel.add(backToLoginButton, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(registerMessageLabel, gbc);

        registerButton.addActionListener(e -> handleRegister());
        backToLoginButton.addActionListener(e -> cardLayout.show(cards, "login"));

        return panel;
    }

    private void handleLogin() {
        String username = loginUsernameField.getText();
        String password = new String(loginPasswordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            loginMessageLabel.setText("Veuillez remplir tous les champs");
            return;
        }

        try {
            DatabaseManager.executeInTransaction(conn -> {
                if (dbManager.validateUser(conn, username, password)) {
                    loginMessageLabel.setForeground(Color.GREEN);
                    loginMessageLabel.setText("Connexion réussie!");
                    // Gérer la connexion réussie : Stocker l'utilisateur connecté
                    User user = dbManager.getUserByUsername(conn, username);
                    loggedInUser = user; 
                    // Mettre à jour la page d'accueil
                    if (homePage != null) {
                        homePage.refreshAfterLogin();
                    }
                    dispose();
                } else {
                    loginMessageLabel.setText("Nom d'utilisateur ou mot de passe incorrect");
                }
            });
        } catch (SQLException ex) {
            loginMessageLabel.setText("Erreur lors de la connexion: " + ex.getMessage());
        }
    }

    private void handleRegister() {
        String username = registerUsernameField.getText();
        String password = new String(registerPasswordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            registerMessageLabel.setText("Veuillez remplir tous les champs");
            return;
        }

        if (!password.equals(confirmPassword)) {
            registerMessageLabel.setText("Les mots de passe ne correspondent pas");
            return;
        }

        try {
            DatabaseManager.executeInTransaction(conn -> {
                User newUser = new User(username, password);
                if (!newUser.isValid()) {
                    registerMessageLabel.setText("Nom d'utilisateur ou mot de passe invalide");
                    return;
                }

                dbManager.createUser(conn, newUser);
                registerMessageLabel.setForeground(Color.GREEN);
                registerMessageLabel.setText("Inscription réussie!");
                // Retour au login après un délai
                Timer timer = new Timer(1500, e -> cardLayout.show(cards, "login"));
                timer.setRepeats(false);
                timer.start();
            });
        } catch (SQLException ex) {
            registerMessageLabel.setText("Erreur lors de l'inscription: " + ex.getMessage());
        }
    }

    // Méthode pour obtenir l'utilisateur connecté
    public static User getLoggedInUser() {
        return loggedInUser;
    }

    public static String getLoggedInUsername() {
        return loggedInUser != null ? loggedInUser.getUsername() : null;  // Retourne le nom d'utilisateur si un utilisateur est connecté, null sinon.
    }

    public static boolean isUserLoggedIn() {
        return loggedInUser != null; // Retourne true si un utilisateur est connecté, false sinon.
    }
}