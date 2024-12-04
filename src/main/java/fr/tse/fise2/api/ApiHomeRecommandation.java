package fr.tse.fise2.api;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;

import fr.tse.fise2.exception.ApiException;

public class ApiHomeRecommandation {

    // Classe pour stocker le nom et l'URL de l'image
    public static class ImageData {
        private String name;
        private String imageUrl;

        public ImageData(String name, String imageUrl) {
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
            return "Name: " + name + ", Image URL: " + imageUrl;
        }
    }

    public List<ImageData> GetImagesAPI() {
        List<ImageData> images = new ArrayList<>();
        try {
            ApiClient apiClient = new ApiClient();

            // Envoyer une requête de test à l'API
            String endpoint = "issues";
            String queryParams = "sort=date_last_updated:desc&limit=10"; // Limiter la réponse à 10 résultats
            JsonNode response = apiClient.sendRequest(endpoint, queryParams);

            JsonNode results = response.get("results");

            for (int i = 0; i < 10; i++) {
                JsonNode numeroTemp = results.get(i);
                
                // Access the "name" field (String)
                String name = numeroTemp.get("name").asText();
                
                // Access the "image" field (JsonNode, which is a nested object)
                JsonNode imageNode = numeroTemp.get("image");
                String imageUrl = imageNode.get("small_url").asText();
                
                // Create ImageData object and add it to the list
                images.add(new ImageData(name, imageUrl));
            }

        } catch (ApiException e) {
            e.printStackTrace();
        }
        return images;
    }

}
