package fr.tse.fise2.model;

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

    public ComicInfo(String name, String imageUrl) {
        this.name = name;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public String toString() {
        return "Comic: " + name + ", Image URL: " + imageUrl;
    }
}

