package fr.tse.fise2.ui.demo;

import fr.tse.fise2.model.ComicsCharacter;
import fr.tse.fise2.ui.CharactersInformation;

import java.util.List;

import javax.swing.JFrame;

/**
 * Classe CharacterInformationDemoTest
 * Cette classe permet de visualiser les informations d'un personnage pour le design.
 * Elle pourra être supprimée à long terme.
 * 
 * @author Luc SHANG
 */
class CharacterInformationDemoTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Character Information");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800);
    
        // Example character info
        ComicsCharacter character = new ComicsCharacter(
            "Spider-Man", 
            "Peter Parker", 
            "Spidey, Web-Slinger", 
            "https://www.nicepng.com/png/detail/46-465451_spider-man-png-spiderman-png.png", 
            "1962-08-15", 
            "Bitten by a radioactive spider, Peter Parker now has spider-like abilities.", 
            "Spider-Man is a superhero appearing in American comic books published by Marvel Comics. Created by writer Stan Lee and artist Steve Ditko, he first appeared in the anthology comic book Amazing Fantasy #15 (August 1962).",
            List.of("Amazing Fantasy #15", "Ultimate Spider-Man #1", "The Amazing Spider-Man #1"),
            List.of("Amazing Fantasy #15", "Ultimate Spider-Man #1", "The Amazing Spider-Man #1"),
            "Marvel Comics", 
            "https://example.com/marvel.jpg", 
             "Bitten by a radioactive spider during a science experiment.", 
            "https://www.marvel.com/characters/spider-man-peter-parker", 
            1
        );
        
        CharactersInformation panel = new CharactersInformation(character);
        frame.add(panel);
        frame.setVisible(true);
    }
}