package fr.tse.fise2.ui;
	
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicScrollBarUI;

import com.fasterxml.jackson.databind.JsonNode;
import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.exception.ApiException;
	
	public class GeneralRecommandation extends JPanel {
		
		// Class to store data related to issues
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
	    
	    
		  private List<ImageData> imagesAPI;
		  

		  // Constructor that initializes the panel 
		    public GeneralRecommandation() {
		    	
		    	//import ImageData
		    	imagesAPI=GetImagesAPI();
		    	
		        // Set the layout to BorderLayout
		        setLayout(new BorderLayout()); 
		        
		        //label at the top
		        JLabel label=new JLabel("Nouveautés",JLabel.CENTER);
		        label.setForeground(Color.blue);
		        add(label,BorderLayout.NORTH);
		        
		 
		        JPanel recommandationPanel = createImage();
		       	        
		        // Wrap the panel in a JScrollPane to make it scrollable
		        JScrollPane scrollPane = new JScrollPane(recommandationPanel);
		        scrollPane.setPreferredSize(new Dimension(400, 300));
		        // custom the scroll bar
	            JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
	            verticalScrollBar.setUnitIncrement(16);  // Défilement plus rapide
	            verticalScrollBar.setUI(new BasicScrollBarUI() {
	                @Override
	                protected void configureScrollBarColors() {
	                    this.thumbColor = Color.CYAN;  // Couleur du curseur
	                    this.trackColor = Color.LIGHT_GRAY;  // Couleur de la piste
	                }
	            });

		        // Set the scroll pane to the current panel layout 
		        
		        add(scrollPane, BorderLayout.CENTER);  
		        
		    
		    }
	   
		
	 // Method to create the JPanel with images taken from the API
	    public JPanel createImage()  {
	    	 JPanel panel = new JPanel();
	    	 panel.setBackground(Color.pink); 
	    	 panel.setLayout(new GridLayout(0,5,0,30));
	    	 panel.setBorder(BorderFactory.createEmptyBorder(20,70, 0, 0));  // 20px at the top, 70 px left
	    	 
	    	 


	        // Create 5 placeholders with image and text
	        for (int i = 0; i < 20; i++) {
	            // Placeholder JPanel for image + name
	            JPanel placeholderPanel = new JPanel();
	            placeholderPanel.setBackground(Color.pink);
	            placeholderPanel.setLayout(new BoxLayout(placeholderPanel, BoxLayout.Y_AXIS)); // Vertical alignment

	            // Create a JLabel for the image (placeholder)
	            JLabel imageLabel = new JLabel();
	            URI imageUrl = null;
	            // Load and scale the image to match the preferred size of the JLabel
	            try { imageUrl = new URI(imagesAPI.get(i).getImageUrl());
	            
	            } 
	            catch(URISyntaxException e) {
	            	// Handle the exception if the URL is malformed
	                System.out.println("Error: The URL provided is malformed.");
	                e.printStackTrace();  // Optionally print the stack trace for debugging
	            }
	            
	            
	            
	            try {
	            	
	            ImageIcon imageIcon = new ImageIcon(imageUrl.toURL());  // Load your image
	            Image img = imageIcon.getImage();  // Get the image from the icon
	            Image scaledImg = img.getScaledInstance(200, 300, Image.SCALE_SMOOTH);  // Scale the image to 300x500 (adjust size here)
	            imageLabel.setIcon(new ImageIcon(scaledImg));  // Set the scaled image as the icon

	            imageLabel.setPreferredSize(new Dimension(200, 300)); 
	            imageLabel.setBorder(BorderFactory.createLineBorder(Color.RED));// Border for the image
	            
	            }
	            catch (MalformedURLException e) {
	            	
	            	// Handle the exception if the URL is malformed
	                System.out.println("Error: The URL provided is malformed.");
	                e.printStackTrace();  // Optionally print the stack trace for debugging
	            }
	            
	           

	            // Create a JLabel for the text description
	            JLabel textLabel = new JLabel(imagesAPI.get(i).getName(), SwingConstants.CENTER);
	            textLabel.setForeground(Color.black);
	           
	            
	            // Add MouseListener to make the image clickable
	            int index = i;  // To use inside the anonymous class
	            imageLabel.addMouseListener(new MouseAdapter() {
	                @Override
	                public void mouseClicked(MouseEvent e) {
	                    // Action when the image is clicked
	                    JOptionPane.showMessageDialog(GeneralRecommandation.this, "Image " + (index + 1) + " clicked");
	                }
	            });
	            
	            

	            // Add the image and text to the placeholder panel
	            placeholderPanel.add(imageLabel);
	            
	            placeholderPanel.add(textLabel);

	            // Add the placeholder panel to the main panel
	            panel.add(placeholderPanel);
	            
	        }

	        return panel;
	    }
	    
	    
	    // method to call the API and get URL and name of issues
	    public List<ImageData> GetImagesAPI() {
	    	
	        List<ImageData> images = new ArrayList<>();
	        try {
	            ApiClient apiClient = new ApiClient();

	            // Envoyer une requête de test à l'API
	            String endpoint = "issues";
	            String queryParams = "sort=date_last_updated:desc&limit=20"; // Limiter la réponse à 10 résultats
	            JsonNode response = apiClient.sendRequest(endpoint, queryParams);

	            JsonNode results = response.get("results");

	            for (int i = 0; i < 20; i++) {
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
