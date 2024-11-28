package fr.tse.fise2.SearchCharacter;

import fr.tse.fise2.SearchCharacter.CharacterInfo;
import fr.tse.fise2.SearchCharacter.CharacterInfoExtractor;
import fr.tse.fise2.SearchCharacter.ComicInfo;
import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.exception.ApiException;

import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.exception.ApiException;

public class Main {
    public static void main(String[] args) {
        try {
            // Création de l'instance ApiClient
            ApiClient apiClient = new ApiClient();

            // Nom du personnage à rechercher
            String characterName = "Batman"; //Frankenstein ou Spider-Man ou Batman

            // Appel à la méthode pour récupérer la liste des personnages
            List<CharacterInfo> characters = CharacterInfoExtractor.getCharacterInfo(apiClient, characterName);

            // Affichage dans la console (optionnel)
            for (CharacterInfo characterInfo : characters) {
                System.out.println("Nom du héros : " + characterInfo.getHeroName());
                System.out.println("Nom réel : " + characterInfo.getRealName());
                System.out.println("Alias : " + characterInfo.getAliases());
                System.out.println("Photo d'origine : " + characterInfo.getPhotoUrl());
                System.out.println("Date de naissance : " + characterInfo.getBirthDate());
                System.out.println("Description : " + characterInfo.getShortDescription());
                System.out.println("Nombre d'apparitions : " + characterInfo.getIssueCount());
                System.out.println("Éditeur : " + characterInfo.getPublisherName());
                System.out.println("Image de l'éditeur : " + characterInfo.getPublisherImage());
                System.out.println("--------------------");
            }

            // Lancer l'interface graphique pour afficher les personnages
            new CharacterGridFrame(characters);

        } catch (ApiException e) {
            System.err.println("Erreur lors de la récupération des informations : " + e.getMessage());
        }
    }
}
