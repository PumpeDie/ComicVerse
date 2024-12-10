package fr.tse.fise2.ui;
	
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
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
import fr.tse.fise2.api.ComicInfoExtractor;
import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.ui.components.ComicTile;
	
	public class GeneralRecommandation extends JPanel {
				   

		  // Constructor that initializes the panel 
		    public GeneralRecommandation() {
		    	
		    	
		        // Set the layout to BorderLayout
		        setLayout(new BorderLayout()); 
		        
		        //label at the top
		        JLabel label=new JLabel("Nouveautés",JLabel.CENTER);
		        Font font = new Font("Arial", Font.PLAIN, 30); 
		        label.setFont(font); 
		        label.setForeground(Color.blue);
		        add(label,BorderLayout.NORTH);
		        
		        
		        JPanel recommandationPanel;
				try {
					recommandationPanel = createImage();
					 // Wrap the panel in a JScrollPane to make it scrollable
			        JScrollPane scrollPane = new JScrollPane(recommandationPanel);
			        scrollPane.setPreferredSize(new Dimension(400, 300));
			        // custom the scroll bar
		            JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
		            verticalScrollBar.setUnitIncrement(16);  // to scroll faster
		            verticalScrollBar.setUI(new BasicScrollBarUI() {
		                @Override
		                protected void configureScrollBarColors() {
		                    this.thumbColor = Color.CYAN;  
		                    this.trackColor = Color.LIGHT_GRAY;  
		                }
		            });

			        // Set the scroll pane to the current panel layout 
			        
			        add(scrollPane, BorderLayout.CENTER);  
			        
					
				} catch (ApiException e) {
					e.printStackTrace();
				}
		       	           
		    }
	   
		
	 // Method to create the JPanel with images taken from the API
	    public JPanel createImage() throws ApiException  {
	    	 JPanel panel = new JPanel();
	    	 panel.setBackground(Color.pink); 
	    	 panel.setLayout(new GridLayout(0,3,10,10));
	    	 panel.setBorder(BorderFactory.createEmptyBorder(20,0, 0, 0));  // 20px at the top, 70 px left
	    	 
	    	 // call API 
	    	 ApiClient apiClient= new ApiClient(); 
	    	 List <ComicInfo> listComic=ComicInfoExtractor.getComicInfo(apiClient,"sort=date_added:desc&limit=21");

	        // Create  comic tile with image and text
	        for (int i = 0; i < 21; i++) {
	            //  JPanel for image + name
	            ComicTile tile =new ComicTile(listComic.get(i));
	   
	            panel.add(tile);
	            
	        }

	        return panel;
	    }
	    
	    
	  

	}
