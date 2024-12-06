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
                '}';
    }
}
