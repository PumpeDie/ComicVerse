package fr.tse.fise2.ui;

import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.api.ComicInfoExtractor;
import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.ui.components.ComicTile;
	
import java.awt.*;

import java.util.List;
import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;

/**
 * Classe pour afficher les recommandations générales
 * 
 * @version 1.0
 * @author Vivien KIM et Lauriane TUTALAMO
 */
public class GeneralRecommandation extends JPanel {

	private List<ComicInfo> listGeneralRecommendation; // Liste pour stocker les résultats de l'API
    private JPanel recommandationPanel; // Panel contenant les comics affichés
    private static final JLabel titleLabel = new JLabel("New", JLabel.CENTER); // Label pour le titre

			
	// Constructor that initializes the panel 
	public GeneralRecommandation() {
		
		// Set the layout to BorderLayout
		setLayout(new BorderLayout()); 
		
		// Création du  titre
		titleLabel.setFont(new Font("Arial", Font.PLAIN, 30));
		titleLabel.setOpaque(true);
		titleLabel.setForeground(Color.blue);
		titleLabel.setBackground(Color.black);
		add(titleLabel,BorderLayout.NORTH);
		
		try {
            // Initialiser la liste avec les données de l'API
            listGeneralRecommendation = fetchComicsFromApi();
            
            // Créer le panel d'affichage des recommandations
            recommandationPanel = createPanelFromList(listGeneralRecommendation);

            JScrollPane scrollPane = new JScrollPane(recommandationPanel);
            scrollPane.setPreferredSize(new Dimension(400, 300));

            JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
            verticalScrollBar.setUnitIncrement(16);
            verticalScrollBar.setUI(new BasicScrollBarUI() {
                @Override
                protected void configureScrollBarColors() {
                    this.thumbColor = Color.CYAN;
                    this.trackColor = Color.LIGHT_GRAY;
                }
            });

            add(scrollPane, BorderLayout.CENTER);
        } catch (ApiException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour récupérer les données depuis l'API et initialiser la liste
    private List<ComicInfo> fetchComicsFromApi() throws ApiException {
        ApiClient apiClient = new ApiClient();
        return ComicInfoExtractor.getComicInfo(apiClient, "sort=date_added:desc&limit=20");
    }

    // Méthode pour créer un panel à partir de la liste des comics
    private JPanel createPanelFromList(List<ComicInfo> comicList) {
        JPanel panel = new JPanel();
        panel.setBackground(Color.white);
        panel.setLayout(new GridLayout(0, 4, 20, 20));

        for (ComicInfo comic : comicList) {
            panel.add(new ComicTile(comic));
        }
        return panel;
    }

    // Méthode pour rafraîchir l'affichage à partir de la liste en mémoire
    public void refreshPanel() {
        if (listGeneralRecommendation != null) {
            // Supprimer l'ancien contenu du panel
            remove(titleLabel);
            removeAll();
            add(titleLabel,BorderLayout.NORTH);

            // Recréer le panel à partir de la liste en mémoire
            recommandationPanel = createPanelFromList(listGeneralRecommendation);

            // Ajouter le nouveau panel au scrollPane
            JScrollPane scrollPane = new JScrollPane(recommandationPanel);
            scrollPane.setPreferredSize(new Dimension(400, 300));

            JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
            verticalScrollBar.setUnitIncrement(16);
            verticalScrollBar.setUI(new BasicScrollBarUI() {
                @Override
                protected void configureScrollBarColors() {
                    this.thumbColor = Color.CYAN;
                    this.trackColor = Color.LIGHT_GRAY;
                }
            });

            // Mettre à jour l'interface graphique
            add(scrollPane, BorderLayout.CENTER);
            revalidate();
            repaint();
        }
    }
}