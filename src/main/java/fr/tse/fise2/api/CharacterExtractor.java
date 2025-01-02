package fr.tse.fise2.api;

import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.ComicsCharacter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Classe CharacterInfoExtractor
 * Cette classe permet de questionner l'API et d'en extraire des informations de personnages.
 * 
 * @author Lauriane TUTALAMO
 */
 public class CharacterExtractor {

    public static List<ComicsCharacter> getCharacterInfo(ApiClient apiClient, String characterName) throws ApiException {
        String endpoint = "characters";
        String queryParams = "filter=name:" + characterName;

        // Appel à l'API pour récupérer la liste des personnages correspondant au nom
        JsonNode response = apiClient.sendRequest(endpoint, queryParams);

        List<ComicsCharacter> characterInfoList = new ArrayList<>();

        if (response.has("results") && response.get("results").size() > 0) {
            JsonNode charactersNode = response.get("results");

            // Itérer sur chaque personnage retourné
            for (JsonNode characterNode : charactersNode) {
                // Nom de héros
                String heroName = characterNode.has("name") ? characterNode.get("name").asText() : "Nom inconnu";

                // Vrai nom
                String realName = characterNode.has("real_name") ? characterNode.get("real_name").asText() : "Inconnu";

                // Aliases
                String aliases = characterNode.has("aliases") ? characterNode.get("aliases").asText().split("\n")[0] : "Aucun alias";

                // Photo d'identité principale
                String photoUrl = null;
                if (characterNode.has("image") && characterNode.get("image").has("original_url")) {
                    photoUrl = characterNode.get("image").get("original_url").asText();
                } else if (characterNode.has("origin") && characterNode.get("origin").has("api_detail_url")) {
                    // Si une URL liée à l'origine est disponible, utilisez cette URL
                    photoUrl = characterNode.get("origin").get("api_detail_url").asText();
                }

                // Anniversaire
                String birthDate = characterNode.has("birth") ? characterNode.get("birth").asText() : "Date inconnue";

                // Description courte
                String shortDescription = characterNode.has("deck") ? characterNode.get("deck").asText() : "Pas de description disponible";

                // Nombre d'apparitions
                int issueCount = characterNode.has("count_of_issue_appearances") ? characterNode.get("count_of_issue_appearances").asInt() : 0;

                // Publisher (éditeur)
                String publisherName = "Inconnu";
                String publisherImage = null;
                if (characterNode.has("publisher")) {
                    JsonNode publisherNode = characterNode.get("publisher");
                    publisherName = publisherNode.has("name") ? publisherNode.get("name").asText() : "Inconnu";
                    publisherImage = publisherNode.has("image") ? publisherNode.get("image").get("original_url").asText() : null;
                }

                // Créer un objet CharacterInfo pour ce personnage
                ComicsCharacter characterInfo = new ComicsCharacter(
                        heroName,
                        realName,
                        aliases,
                        photoUrl, // Utilisation de l'image principale
                        birthDate,
                        shortDescription,
                        issueCount,
                        publisherName,
                        publisherImage
                );

                // Ajouter l'objet CharacterInfo à la liste
                characterInfoList.add(characterInfo);
            }
        } else {
            throw new ApiException("Aucun résultat trouvé pour le personnage : " + characterName);
        }

        // Trier la liste par ordre alphabétique selon le nom du héros
        Collections.sort(characterInfoList, Comparator.comparing(ComicsCharacter::getHeroName));

        // Retourner la liste triée de personnages
        return characterInfoList;
    }
}