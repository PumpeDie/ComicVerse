package fr.tse.fise2.api;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

import fr.tse.fise2.exception.ApiException;

public class ApiHomeRecommandation {
	
	private List<String> images =new ArrayList<String>();
	
	
	public List<String>  GetImagesAPI(){
		 try {
             ApiClient apiClient = new ApiClient();

             // Envoyer une requête de test à l'API Comic Vine
             String endpoint = "issues";
             String queryParams = "sort=date_last_updated:desc&limit=10"; // Limiter la réponse à 1 résultat pour le test
             JsonNode response = apiClient.sendRequest(endpoint, queryParams);
             
             JsonNode results = response.get("results");
             
             
             
             for (int i = 0; i < 10; i++) {
				
			 JsonNode numeroTemp=results.get(i);
             // Access the "name" field (String)
             String name = numeroTemp.get("name").asText();

             // Access the "image" field (JsonNode, which is a nested object)
             JsonNode imageNode = numeroTemp.get("image");

             // Extract fields from the "image" object
             String imageUrl = imageNode.get("small_url").asText();
             images.add(imageUrl);
             }
             

             // Gestion de la réponse
             
             
         } catch (ApiException e) {
             e.printStackTrace();
         }
		 return images;
	}

}
