package fr.tse.fise2.ui;
	
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import fr.tse.fise2.api.ApiHomeRecommandation;
import fr.tse.fise2.api.ApiHomeRecommandation.ImageData;
	
	public class GeneralRecommandation extends JPanel {
		
		  private JPanel cardPanel;
		  private CardLayout cardLayout;
		  private JPanel buttonPanel;
		  private JButton switchButton;
		  private Boolean east=true;
		  private List<ImageData> imagesAPI;
		  private Boolean firstFive=true;

		  // Constructor that initializes the panel with CardLayout and 2 FlowLayout panels
		    public GeneralRecommandation() {
		    	
		    	//importation des images
		    	
		    	
		    	ApiHomeRecommandation test=new ApiHomeRecommandation();
		    	imagesAPI=test.GetImagesAPI();
		        // Set the layout to BorderLayout
		        setLayout(new BorderLayout());
		        
		        // Initialize the CardLayout and cardPanel
		        cardLayout = new CardLayout();
		        cardPanel = new JPanel(cardLayout);
		        
		        
		        
		        // Create two panels with FlowLayout, each containing 5 image placeholders
		        JPanel firstBoxLayoutPanel = createImage(0);
		        
		        JPanel secondBoxLayoutPanel = createImage(5);
		        
		        
		        // Add both FlowLayout panels to the CardLayout panel
		        cardPanel.add(firstBoxLayoutPanel, "First Panel");
		        cardPanel.add(secondBoxLayoutPanel, "Second Panel");

		        // Add the cardPanel to the center of the GeneralRecommandation panel
		        add(cardPanel, BorderLayout.CENTER);
		        
		        // Create the switch button and add action listener
		        switchButton = new JButton("Switch");
		        switchButton.setPreferredSize(new Dimension(100, 30));  // Custom small size for the button
		        switchButton.setFont(new Font("Arial", Font.PLAIN, 12));  // Optionally change the font size
		        
		        switchButton.setBackground(new Color(70, 130, 180)); // Bleu acier
		        switchButton.setForeground(Color.WHITE); // Texte en blanc
		        
		        // Ajouter un effet de survol
		        switchButton.addMouseListener(new java.awt.event.MouseAdapter() {
		            public void mouseEntered(java.awt.event.MouseEvent evt) {
		                switchButton.setBackground(new Color(100, 149, 237)); // Change au survol (bleu clair)
		            }
		            public void mouseExited(java.awt.event.MouseEvent evt) {
		                switchButton.setBackground(new Color(70, 130, 180)); // Rétablir la couleur d'origine
		            }
		        });
		        
		        switchButton.addActionListener(e -> {
		            // Switch to the next panel
		            cardLayout.next(cardPanel);

		            // Move the button to the top
		            moveButton();
		        });

		        // Create a JPanel for the button, and initially add the button to the SOUTH
		        buttonPanel = new JPanel();
		        buttonPanel.setBackground(Color.pink);
		        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS)); // Vertical alignment
		        buttonPanel.add(Box.createVerticalGlue());  // This will push the button towards the center
		        buttonPanel.add(switchButton);
		        buttonPanel.add(Box.createVerticalGlue());  // This will push the button towards the center
		        add(buttonPanel, BorderLayout.EAST);  // Initially add to the left side
		    }

		    // Method to move the button to the top
		    private void moveButton() {
		        // Remove the button from its current position
		        remove(buttonPanel);
		        
		        // Add the button to the top (north) of the panel
		        if ( east==true ) {
		        add(buttonPanel, BorderLayout.WEST);
		        east=false;
		        }
		        else {
					add(buttonPanel,BorderLayout.EAST);
					east=true;
				}
		        // Revalidate and repaint the panel to apply the changes
		        revalidate();
		        repaint();
		    }
		
	   
		
	 // Method to create the JPanel with 5 placeholders for images
	    public JPanel createImage(int firstFive)  {
	    	 JPanel panel = new JPanel();
	    	 panel.setBackground(Color.pink); // Midnight Blue
	    	 panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
	    	 
	    	 panel.add(Box.createHorizontalStrut(50));


	        // Create 5 placeholders with image and text
	        for (int i = 0; i < 5; i++) {
	            // Placeholder JPanel for image + description
	            JPanel placeholderPanel = new JPanel();
	            placeholderPanel.setBackground(Color.pink);
	            placeholderPanel.setLayout(new BoxLayout(placeholderPanel, BoxLayout.Y_AXIS)); // Vertical alignment

	            // Create a JLabel for the image (placeholder)
	            JLabel imageLabel = new JLabel();
	            URI imageUrl = null;
	            // Load and scale the image to match the preferred size of the JLabel
	            try { imageUrl = new URI(imagesAPI.get(i+firstFive).getImageUrl());
	            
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

	            imageLabel.setPreferredSize(new Dimension(200, 300)); // Ensure the placeholder is 300x500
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
	            
	         // Add a horizontal gap between the placeholders
	            if (i < 4) {  // To avoid adding extra space after the last placeholder
	                panel.add(Box.createHorizontalStrut(100));  // Creates a horizontal space of 20px
	            }
	        }

	        return panel;
	    }

	}
