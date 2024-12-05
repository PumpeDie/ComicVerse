package fr.tse.fise2;

import java.io.IOException;
import java.util.List;
import java.util.logging.LogManager;

import fr.tse.fise2.api.ApiHomeRecommandation;
import fr.tse.fise2.ui.MainWindow;

/**
 * Point d'entrée de l'application
 * 
 */
public class App {
    public static void main(String[] args) {
        try {
            // Charger la configuration du logger
            LogManager.getLogManager().readConfiguration(
                App.class.getClassLoader().getResourceAsStream("logging.properties")
            );
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
       
        // try {
        //     ApiClient apiClient = new ApiClient();

        //     // Envoyer une requête de test à l'API Comic Vine
        //     String endpoint = "search";
        //     String queryParams = "query=Batman"; // Limiter la réponse à 1 résultat pour le test
        //     JsonNode response = apiClient.sendRequest(endpoint, queryParams);

        //     // Afficher la réponse
        //     System.out.println(response.toPrettyString());
        // } catch (ApiException e) {
        //     e.printStackTrace();
        // }

        // Initialize the main application window which will show the home page
        new MainWindow();
    }
}