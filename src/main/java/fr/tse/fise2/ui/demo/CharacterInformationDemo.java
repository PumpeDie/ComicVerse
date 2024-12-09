package fr.tse.fise2.ui.demo;
import fr.tse.fise2.model.CharacterInfo;
import fr.tse.fise2.ui.CharactersInformation;
import javax.swing.JFrame;
/**
 * This class is used to display the information of a character chosen by the user.
 * The JLabel displays the name of the character and the JTextArea displays the information of the character.
 * The information displayed are the name, the real name, the birth date, the aliases, the count of issue appeareance, the associated image, a mark and a description.
 */

class CharacterInformationDemoTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Character Information");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800);
    
        // Example character info
        CharacterInfo character = new CharacterInfo("Spider-Man", "Peter Parker", "Spidey, Web-Slinger",
                "https://www.nicepng.com/png/detail/46-465451_spider-man-png-spiderman-png.png", "1962-08-15",
                "Bitten by a radioactive spider, Peter Parker now has spider-like abilities.", 1000,
                "Marvel Comics", "https://example.com/marvel.jpg");
    
        CharactersInformation panel = new CharactersInformation(character);
        frame.add(panel);
        frame.setVisible(true);
    }
}