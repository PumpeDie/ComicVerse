package fr.tse.fise2.ui.panels;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicScrollBarUI;

import fr.tse.fise2.model.Comic;
import fr.tse.fise2.model.Library;
import fr.tse.fise2.ui.components.ComicCard;

public class LibraryPanel extends JPanel {
	
    // Define the panel for each card
    private JPanel lecturePrevuePanel;
    private JPanel lectureEnCoursPanel;
    private JPanel lectureFiniePanel;
    private JPanel allLibraryPanel;

    // CardLayout to manage switching between panels
    private CardLayout cardLayout;
    
    private List<Comic> comics=Library.getComicsLibrary();

    public LibraryPanel () {
        // Set the layout to CardLayout
        cardLayout = new CardLayout();
        setLayout(cardLayout);
        

        // Initialize each panel
        lecturePrevuePanel = createPanel(comics, 0);
        lectureEnCoursPanel = createPanel(comics, 1);
        lectureFiniePanel = createPanel(comics, 2);
        allLibraryPanel =createPanel(comics,3);

        // Add the panels to the CardLayout
        add(lecturePrevuePanel, "Lecture prévue");
        add(lectureEnCoursPanel, "Lecture en cours");
        add(lectureFiniePanel, "Lecture finie");
        add(allLibraryPanel,"all");

        
    }

    

    // Method to create the individual panels
    private JPanel createPanel(List<Comic> comics, int choice) {
        JPanel globalPanel = new JPanel();
        JPanel panel = new JPanel();
        panel.setBackground(Color.white);
        panel.setLayout(new GridLayout(0, 4, 20, 20));

        if (choice==3 ){
            for (Comic comic : comics) {

                panel.add(new ComicCard(comic));
            }

        }
        else
        {
        for (Comic comic : comics) {
            if (comic.getReadingStatus() == choice)
                panel.add(new ComicCard(comic));
                }
        }       

        globalPanel.setLayout(new BorderLayout());

        // Ajouter le navpanel au scrollPane
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
        verticalScrollBar.setUnitIncrement(16);
        verticalScrollBar.setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = Color.CYAN;
                this.trackColor = Color.LIGHT_GRAY;
            }
        });
        
        globalPanel.add(scrollPane, BorderLayout.CENTER);

        // panel pour switch entre les panels
        JPanel navPanel =new JPanel();
        navPanel.setLayout(new FlowLayout());
        // Button to switch to "Lecture prévue"
        JButton lecturePrevueButton = new JButton("Plan to read");
        lecturePrevueButton.setBackground(new Color(0, 123, 255)); // Light blue
        lecturePrevueButton.setForeground(Color.WHITE); // White text
        lecturePrevueButton.addActionListener(e -> cardLayout.show(this, "Plan to read"));
    
        navPanel.add(lecturePrevueButton);
        
        // Button to switch to "Lecture en cours"
        JButton lectureEnCoursButton = new JButton("Reading");
        lectureEnCoursButton.addActionListener(e -> cardLayout.show(this, "reading"));
        lectureEnCoursButton.setBackground(new Color(0, 123, 255)); // Light blue
        lectureEnCoursButton.setForeground(Color.WHITE); // White text
        navPanel.add(lectureEnCoursButton);
        
        // Button to switch to "Lecture finie"
        JButton lectureFinieButton = new JButton("Completed");
        lectureFinieButton.addActionListener(e -> cardLayout.show(this, "Completed"));
        lectureFinieButton.setBackground(new Color(0, 123, 255)); // Light blue
        lectureFinieButton.setForeground(Color.WHITE); // White text
        navPanel.add(lectureFinieButton);

        // Button to switch to "allComics"
        JButton all= new JButton("All");
        all.addActionListener(e -> cardLayout.show(this, "all"));
        navPanel.add(all);


        
        globalPanel.add(navPanel, BorderLayout.SOUTH);
        
        // Add the Refresh button at the top (North) of the global panel
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshAllPanels(comics));
        globalPanel.add(refreshButton, BorderLayout.NORTH);
        
        return globalPanel;
    }
    
    // Method to refresh the panel content
    private void refreshPanel(JScrollPane scrollPane, List<Comic> comics, int choice) {
        // Get the panel inside the JScrollPane (assuming it's a JPanel)
        JPanel panel = (JPanel) scrollPane.getViewport().getView();
        

        // Remove all current components from the panel (clearing the old comics)
        panel.removeAll();

        // Recreate the panel with the updated comics
        JPanel newPanel = new JPanel();
        newPanel.setBackground(Color.white);
        newPanel.setLayout(new GridLayout(0, 4, 20, 20));

        if (choice==3 ){
            for (Comic comic : Library.getComicsLibrary()) {

                newPanel.add(new ComicCard(comic));
            }

        }
        else
        {
        for (Comic comic : Library.getComicsLibrary()) {
            if (comic.getReadingStatus() == choice)
                newPanel.add(new ComicCard(comic));
                }
        }       
        // Replace the old panel with the new one
        scrollPane.setViewportView(newPanel);

        // Revalidate and repaint the panel to update the layout
        newPanel.revalidate();
        newPanel.repaint();
    }
    
   // Method to refresh all three panels at the same time
    public void refreshAllPanels(List<Comic> comics) {
        // Refresh each panel by calling refreshPanel for each one
        refreshPanel((JScrollPane) lecturePrevuePanel.getComponent(0), comics, 0); // "Lecture prévue"
        refreshPanel((JScrollPane) lectureEnCoursPanel.getComponent(0), comics, 1); // "Lecture en cours"
        refreshPanel((JScrollPane) lectureFiniePanel.getComponent(0), comics, 2); // "Lecture finie"
        refreshPanel((JScrollPane) allLibraryPanel.getComponent(0), comics, 3); // "Lecture finie"
    }

    // Method to switch to a specific card
    public void showCard(String cardName) {
        cardLayout.show(this, cardName);
    }
    
    
    public void setComics(List<Comic> comics) {
        this.comics = comics;
    }
    public void getComics(List<Comic> comics) {
        this.comics = comics;
    }
}
