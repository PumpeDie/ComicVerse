package fr.tse.fise2.model;

/**
 * Classe Character
 * Cette classe permet de stocker les informations d'un personnage.
 * 
 * @version 1.0
 * @author Lauriane TUTALAMO
 */
public class ComicsCharacter {
    private final String heroName;
    private final String realName;
    private final String aliases;
    private final String photoUrl;
    private final String birthDate;
    private final String shortDescription;
    private final int issueCount;
    private final String publisherName;
    private final String publisherImage;

    // Constructeur 
    public ComicsCharacter(String heroName, String realName, String aliases, String photoUrl, String birthDate,
                         String shortDescription, int issueCount, String publisherName, String publisherImage) {
        this.heroName = heroName;
        this.realName = realName;
        this.aliases = aliases;
        this.photoUrl = photoUrl;
        this.birthDate = birthDate;
        this.shortDescription = shortDescription;
        this.issueCount = issueCount;
        this.publisherName = publisherName;
        this.publisherImage = publisherImage; 
    }        

    // Getters
    public String getHeroName() {
        return heroName;
    }

    public String getRealName() {
        return realName;
    }

    public String getAliases() {
        return aliases;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public int getIssueCount() {
        return issueCount;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public String getPublisherImage() {
        return publisherImage;
    }

    // Méthode toString
    @Override
    public String toString() {
        return "Character Information:\n" +
                "----------------------\n" +
                "Hero Name: " + (heroName != null ? heroName : "Inconnu") + "\n" +
                "Real Name: " + (realName != null ? realName : "Inconnu") + "\n" +
                "Aliases: " + (aliases != null ? aliases : "Aucun alias") + "\n" +
                "Photo URL: " + (photoUrl != null ? photoUrl : "Aucune photo") + "\n" +
                "Birth Date: " + (birthDate != null ? birthDate : "Inconnue") + "\n" +
                "Short Description: " + (shortDescription != null ? shortDescription : "Aucune description") + "\n" +
                "Issue Count: " + issueCount + "\n" +
                "Publisher: " + (publisherName != null ? publisherName : "Inconnu") + "\n" +
                "Publisher Image URL: " + (publisherImage != null ? publisherImage : "Aucune image") + "\n";
    }
}