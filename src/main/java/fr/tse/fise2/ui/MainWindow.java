package fr.tse.fise2.ui;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MainWindow extends JFrame {
	
    public MainWindow() {
        // Set up the window properties
        setTitle("Comic Catalog Application");

        // Set the window to maximized mode
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximize the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Ensure the application exits when the window is closed

        // Create an instance of HomePage and add it to the frame
        HomePage homePage = new HomePage();
        add(homePage, BorderLayout.CENTER); // Add HomePage to the center of the window
        //
        

        // Make the window visible
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow());
    }
}