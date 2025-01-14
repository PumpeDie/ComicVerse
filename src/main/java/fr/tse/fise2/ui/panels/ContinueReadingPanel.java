package fr.tse.fise2.ui.panels;

import javax.swing.*;
import fr.tse.fise2.model.Comic;
import fr.tse.fise2.model.ComicManager;
import fr.tse.fise2.ui.components.ComicCard;

import java.awt.*;
import java.awt.event.*;
import java.util.Collections;
import java.util.List;

public class ContinueReadingPanel extends JPanel {

    private JPanel cardPanel;  // Container for the panels
    private CardLayout cardLayout;  // CardLayout to switch between panels
    private static JPanel panel1, panel2, comicPanel1, comicPanel2; // Panels for the two sections
    private JButton switchButton;  // Button to switch between panels
    private JButton refreshButton;  // Button to refresh the comics in the current panel

    public ContinueReadingPanel() {
        setLayout(new BorderLayout());  // Main layout for the panel
        
        // Initialize CardLayout and the panel container
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Panel for the first label and comic cards (Comics You Haven't Finished)
        panel1 = new JPanel();
        panel1.setLayout(new BorderLayout());
        
        JLabel label1 = new JLabel("Comics You Haven't Finished", SwingConstants.CENTER);
        panel1.add(label1, BorderLayout.NORTH);
        
        comicPanel1 = new JPanel();
        comicPanel1.setLayout(new GridLayout(1, 5)); // Set GridLayout with 1 row and 5 columns
        JScrollPane scrollPane1 = new JScrollPane(comicPanel1, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        panel1.add(scrollPane1, BorderLayout.CENTER);
        
        cardPanel.add(panel1, "Panel 1");

        // Panel for the second label and comic cards (Comics You Wanted to Start)
        panel2 = new JPanel();
        panel2.setLayout(new BorderLayout());
        
        JLabel label2 = new JLabel("Comics You Wanted to Start", SwingConstants.CENTER);
        panel2.add(label2, BorderLayout.NORTH);
        
        comicPanel2 = new JPanel();
        comicPanel2.setLayout(new GridLayout(1, 5)); // Set GridLayout with 1 row and 5 columns
        JScrollPane scrollPane2 = new JScrollPane(comicPanel2, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        panel2.add(scrollPane2, BorderLayout.CENTER);
        
        cardPanel.add(panel2, "Panel 2");

        // Add the card panel (container for both panels) to the main layout
        add(cardPanel, BorderLayout.CENTER);

        // Button to switch between panels
        switchButton = new JButton("Switch Panel");
        switchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Switch to the next panel
                cardLayout.next(cardPanel);
            }
        });
        
        // Button to refresh the current panel
        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Refresh the comics in the currently visible panel
                refreshComics();
            }
        });

        // Add both buttons to the bottom panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(switchButton);
        buttonPanel.add(refreshButton);
        
        add(buttonPanel, BorderLayout.SOUTH);

        // Initial loading of comics
        refreshComics();
    }

    public static void refreshComics() {
        // Clear the current comics in both panels
        comicPanel1.removeAll();
        comicPanel2.removeAll();
        
        // Get a list of comics that are in the library
        List<Comic> comicsInLibrary = ComicManager.getComicsList();

        // Shuffle the comics randomly
        Collections.shuffle(comicsInLibrary);

        // Add 5 random comics to the first panel (Comics You Haven't Finished)
        int count = 0;
        for (Comic comic : comicsInLibrary) {
            if (count >= 5) break;
            if(comic.getReadingStatus() == 1){ // Reading status == 1 means comics not finished
                comicPanel1.add(new ComicCard(comic));
                count++;
            }
        }

        // Add 5 random comics to the second panel (Comics You Wanted to Start)
        count = 0;
        for (Comic comic : comicsInLibrary) {
            if (count >= 5) break;
            if(comic.getReadingStatus() == 0){ // Reading status == 0 means comics not started
                comicPanel2.add(new ComicCard(comic));
                count++;
            }
        }

        // Revalidate and repaint the panels to update the display
        comicPanel1.revalidate();
        comicPanel1.repaint();
        comicPanel2.revalidate();
        comicPanel2.repaint();
    }

    public static void main(String[] args) {
        // Create a JFrame to display the ContinueReadingPanel
        JFrame frame = new JFrame("Continue Reading Panel");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);  // Set frame size
        frame.add(new ContinueReadingPanel());  // Add the ContinueReadingPanel to the frame
        frame.setVisible(true);
    }
}
