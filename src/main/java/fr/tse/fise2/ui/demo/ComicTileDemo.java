package fr.tse.fise2.ui.demo;

import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.ui.LoginFrame;
import fr.tse.fise2.ui.components.ComicTile;
import fr.tse.fise2.model.User;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

/**
 * Classe ComicTileDemo
 * Cette classe permet de visualiser une vignette pour les comics pour le design.
 * Elle pourra être supprimée à long terme.
 */
public class ComicTileDemo {
    private JFrame frame;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ComicTileDemo().show();
        });
    }
    
    public ComicTileDemo() {
        LoginFrame.loggedInUser = new User("demo", "demo");
        initializeFrame();
    }

    private void initializeFrame() {
        frame = new JFrame("Comic Tile Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 500);
        frame.setLayout(new BorderLayout());
        
        ComicInfo demoComic = createDemoComic();
        ComicTile comicTile = new ComicTile(demoComic);
        frame.add(comicTile, BorderLayout.CENTER);
        
        addWindowListener();
    }

    private ComicInfo createDemoComic() {
        return new ComicInfo(
            "Amazing Spider-Man #1",
            "https://www.nicepng.com/png/detail/46-465451_spider-man-png-spiderman-png.png",
            List.of(),
            "",
            List.of(),
            "Demo deck",
            "Demo description",
            "2024-03"
        );
    }
    
    private void addWindowListener() {
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cleanupDemo();
            }
        });
    }
    
    private void cleanupDemo() {
        if (LoginFrame.loggedInUser != null) {
            LoginFrame.loggedInUser = null;
            System.out.println("Session de démo terminée");
        }
    }
    
    public void show() {
        frame.setVisible(true);
    }
}