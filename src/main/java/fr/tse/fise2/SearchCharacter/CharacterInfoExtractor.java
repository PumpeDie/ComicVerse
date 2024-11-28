package fr.tse.fise2.SearchCharacter;

import com.fasterxml.jackson.databind.JsonNode;

import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.exception.ApiException;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class CharacterInfoExtractor {

    public static List<CharacterInfo> getCharacterInfo(ApiClient apiClient, String characterName) throws ApiException {
        String endpoint = "characters";
        String queryParams = "filter=name:" + characterName;

        // Appel à l'API pour récupérer la liste des personnages correspondant au nom
        JsonNode response = apiClient.sendRequest(endpoint, queryParams);

        List<CharacterInfo> characterInfoList = new ArrayList<>();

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
                CharacterInfo characterInfo = new CharacterInfo(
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

        // Retourner la liste de personnages
        return characterInfoList;
    }
}
