package fr.tse.fise2.api;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.ComicInfo;

public class ComicInfoExtractor {

	 public static List<ComicInfo> getComicInfo(ApiClient apiClient, String queryParams) throws ApiException {
	        String endpoint = "volumes";
	        

	        // Appel à l'API pour récupérer la liste des personnages correspondant au nom
	        JsonNode response = apiClient.sendRequest(endpoint, queryParams);

	        List<ComicInfo> comicInfoList = new ArrayList<>();

	        if (response.has("results") && response.get("results").size() > 0) {
	            JsonNode comicsNode = response.get("results");

	            // Itérer sur chaque personnage retourné
	            for (JsonNode comicNode : comicsNode) {
	                // Nom du volume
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
	                
	                // pas les infos
	                List<String> aliases = new ArrayList<>();
	                List<String> characterCredits = new ArrayList<>();

	                // Créer un objet CharacterInfo pour ce personnage
	                ComicInfo comicInfo = new ComicInfo(
	                		issueName,
	                		imageUrl,
	                		aliases,
	                		apiDetailUrl,
	                		characterCredits,
	                		deck,
	                		description,
	                		coverDate
	                );

	                // Ajouter l'objet CharacterInfo à la liste
	                comicInfoList.add(comicInfo);
	            }
	        } else {
	            throw new ApiException("Problème pour trouver les issues");
	       
	        }
	        // Retourner la liste de issues
	        return comicInfoList;
	    }
	 }
	 
	 
	 
	 
	 