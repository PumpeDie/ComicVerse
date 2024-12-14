package fr.tse.fise2.model;

import java.util.List;

/*
 * Classe ComicInfo
 * Cette classe permet de stocker les informations des comics.
 * Classe à améliorer ou supprimer.
 * 
 *  @autor Lauriane TUTALAMO
 */

public class ComicInfo {
    private final String name;
    private final String imageUrl;
    private final List<String> aliases; // Liste des alias
    private final String apiDetailUrl; // URL des détails
    private final List<String> characterCredits; // Liste des personnages
    private final String deck; // Résumé succinct
    private final String description; // Description détaillée
    private final String coverDate; // Date de publication imprimée sur la couverture
    private Boolean inFavorite; // Pour savoir si le comic est dans les favoris
    private Boolean inLibrary; // Pour savoir si le comic est dans la bibliothèque
    private  Boolean inPurchase;  // Pour savoir si le comic est dans la liste d'achat
    
        public ComicInfo(
            String name,
            String imageUrl,
            List<String> aliases,
            String apiDetailUrl,
            List<String> characterCredits,
            String deck,
            String description,
            String coverDate
        ) {
            this.name = name;
            this.imageUrl = imageUrl;
            this.aliases = aliases;
            this.apiDetailUrl = apiDetailUrl;
            this.characterCredits = characterCredits;
            this.deck = deck;
            this.description = description;
            this.coverDate = coverDate;
            ComicInfoListSetter();
        }
    
        public void ComicInfoListSetter(){
            this.inFavorite=false;
            this.inLibrary=false;
            this.inPurchase=false;

    }

    // Getters
    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public List<String> getAliases() {
        return aliases;
    }

    public String getApiDetailUrl() {
        return apiDetailUrl;
    }

    public List<String> getCharacterCredits() {
        return characterCredits;
    }

    public String getDeck() {
        return deck;
    }

    public String getDescription() {
        return description;
    }

    public String getCoverDate() {
        return coverDate;
    }


    public Boolean getInFavorite() {
        return inFavorite;
    }

    public Boolean getInLibrary() {
        return inLibrary;
    }

    public Boolean getInPurchase() {
        return inPurchase;
    }

    public void setInFavorite(Boolean inFavorite) {
        this.inFavorite = inFavorite;
    }

    public void setInLibrary(Boolean inLibrary) {
        this.inLibrary = inLibrary;
    }

    public void setInPurchase(Boolean inPurchase) {
        this.inPurchase = inPurchase;
    }

    @Override
    public String toString() {
        return "ComicInfo{" +
                "name='" + name + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", aliases=" + String.join(", ", aliases) +
                ", apiDetailUrl='" + apiDetailUrl + '\'' +
                ", characterCredits=" + String.join(", ", characterCredits) +
                ", deck='" + deck + '\'' +
                ", description='" + description + '\'' +
                ", coverDate='" + coverDate + '\'' +
                ", inFavorite=" + inFavorite +
               ", inLibrary=" + inLibrary +
               ", inPurchase=" + inPurchase +
                '}';
    }
}
