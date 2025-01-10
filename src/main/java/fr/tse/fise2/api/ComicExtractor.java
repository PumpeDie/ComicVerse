package fr.tse.fise2.api;

import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.Comic;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

// TODO: Revoir le fonctionnement de cette classe comme pour CharacterExtractor (regardez la classe ComicsCharacter pour les informations nécessaires et CharacterExtractor pour savoir comment les récupérer sinon demander à Lauriane)
// TODO: faire 2 fonctions (getComicByName anciennement getComicInfo et getComicById) pour récupérer les informations d'un comic par son nom ou son ID (encore une fois regardez la classe ComicsCharacter pour les informations nécessaires et CharacterExtractor pour savoir comment les récupérer sinon demander à Lauriane)

/**
 * Classe pour extraire les informations des comics
 * 
 * @version 1.0
 * @author Vivien KIM et Lauriane TUTALAMO
 */ 
public class ComicExtractor {

	public static List<Comic> getComicInfo(ApiClient apiClient, String queryParams) throws ApiException {
		String endpoint = "volumes";
		
		// Appel à l'API pour récupérer la liste des personnages correspondant au nom
		JsonNode response = apiClient.sendRequest(endpoint, queryParams);

		List<Comic> comicInfoList = new ArrayList<>();

		if (response.has("results") && response.get("results").size() > 0) {
			JsonNode comicsNode = response.get("results");

			// Itérer sur chaque personnage retourné
			for (JsonNode comicNode : comicsNode) {
				// Nom du volume associé à l'issue
				String issueName = comicNode.has("name") ? comicNode.get("name").asText() : "Nom inconnu";

				// URL image
				String imageUrl = null;
				if (comicNode.has("image") && comicNode.get("image").has("small_url")) {
					imageUrl = comicNode.get("image").get("small_url").asText();
				}
				
				// URL des détails
				String apiDetailUrl= comicNode.has("api_detail_url") ? comicNode.get("api_detail_url").asText() : "Inconnu";
				
				// Résumé succinct
				String deck=comicNode.has("deck") ? comicNode.get("deck").asText() : "Inconnu";
				
				// Description détaillée
				String description =comicNode.has("description") ? comicNode.get("description").asText() : "Inconnu";
				
				// Date de publication imprimée sur la couverture
				String coverDate=comicNode.has("cover_date") ? comicNode.get("cover_date").asText() : "Inconnu";
				
				

				// TODO: Bien sûr qu'il n'y a pas ces informations pour l'instant, il faut les récupérer (car elles sont primordiales pour l'affichage des détails du comic et peut être pour la recommandation de Bob) en appelant getComicById (à créer) pour récupérer les informations détaillées du comic (voir la classe CharacterExtractor pour avoir une idée de comment faire sinon demander à Lauriane)
				// pas les infos
				List<String> aliases = new ArrayList<>();
				List<String> characterCredits = new ArrayList<>();



				//id
				int id = comicNode.has("id") ? comicNode.get("id").asInt(): 00;

				// Créer un objet CharacterInfo pour ce personnage
				Comic comicInfo = new Comic(
						issueName,
						imageUrl,
						aliases,
						apiDetailUrl,
						characterCredits,
						null, // TODO: null pour l'instant mais doit être rempli
						deck,
						description,
						coverDate,
						id
				);

				// Ajouter l'objet CharacterInfo à la liste
				comicInfoList.add(comicInfo);
			}
		} else {
			throw new ApiException("Unable to load comics. Please try again later.");
		}
		return comicInfoList;	// Retourner la liste de issues
	}

	public static Comic getComicFromURL(ApiClient apiClient, String queryParams,String URL,int readStatus) throws ApiException {
		
		// Appel à l'API pour récupérer la liste des personnages correspondant au nom
		JsonNode response = apiClient.sendRequestFromURL(URL, queryParams);

		if (response.has("results") && response.get("results").size() > 0) {
			JsonNode comicNode = response.get("results");

			
			
				// Nom du volume associé à l'issue
				String issueName = comicNode.has("name") ? comicNode.get("name").asText() : "Nom inconnu";

				// URL image
				String imageUrl = null;
				if (comicNode.has("image") && comicNode.get("image").has("small_url")) {
					imageUrl = comicNode.get("image").get("small_url").asText();
				}
				
				// URL des détails
				String apiDetailUrl= comicNode.has("api_detail_url") ? comicNode.get("api_detail_url").asText() : "Inconnu";
				
				// Résumé succinct
				String deck=comicNode.has("deck") ? comicNode.get("deck").asText() : "Inconnu";
				
				// Description détaillée
				String description =comicNode.has("description") ? comicNode.get("description").asText() : "Inconnu";
				
				// Date de publication imprimée sur la couverture
				String coverDate=comicNode.has("cover_date") ? comicNode.get("cover_date").asText() : "Inconnu";
				
				

				// TODO: Bien sûr qu'il n'y a pas ces informations pour l'instant, il faut les récupérer (car elles sont primordiales pour l'affichage des détails du comic et peut être pour la recommandation de Bob) en appelant getComicById (à créer) pour récupérer les informations détaillées du comic (voir la classe CharacterExtractor pour avoir une idée de comment faire sinon demander à Lauriane)
				// pas les infos
				List<String> aliases = new ArrayList<>();
				List<String> characterCredits = new ArrayList<>();

				//id
				int id = comicNode.has("id") ? comicNode.get("id").asInt(): 00;

				// Créer un objet CharacterInfo pour ce personnage
				Comic comicInfo = new Comic(
						issueName,
						imageUrl,
						aliases,
						apiDetailUrl,
						characterCredits,
						null, // TODO: null pour l'instant mais doit être rempli
						deck,
						description,
						coverDate,
						id
				);

				//gerer l'état du comic rapport au compte utilisateur

				comicInfo.setReadingStatus(readStatus);
				comicInfo.setInLibrary(true);

				// Ajouter l'objet CharacterInfo à la liste
				return comicInfo;
			
		} else {
			throw new ApiException("Unable to load comics. Please try again later.");
		}
		
	}
}