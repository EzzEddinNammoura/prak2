package gui;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import business.Haushaltsroboter;
import business.HaushaltsroboterModel;
import javafx.stage.Stage;

public class HaushaltsroboterControll {
	
	
	HaushaltsroboterModel hmodel;
	HaushaltsroboterView hview;
	
	
	
	public HaushaltsroboterControll(Stage st) {
		
		hmodel = new HaushaltsroboterModel();
		hview = new HaushaltsroboterView(this, hmodel, st);
		
		
		
		
	}
	
	
	  void leseAusDatei(String typ){
	    	try {
	      		if("csv".equals(typ)){
	      			
	      			hmodel.leseAusDatei(typ);
	      		
	      			
	      	  			hview.zeigeInformationsfensterAn(
	      	  	   			"Der Haushaltsroboter wurde gelesen!");
	      		}
	       		else{
		   			hview.zeigeInformationsfensterAn(
		   				"Noch nicht implementiert!");
		   		}
			}
			catch(IOException exc){
				hview.zeigeFehlermeldungsfensterAn(
					"IOException beim Lesen!");
			}
			catch(Exception exc){
				hview.zeigeFehlermeldungsfensterAn(
					"Unbekannter Fehler beim Lesen!");
			}
		}
	  
	  
	  
			
		 void schreibeHaushaltsroboterInCsvDatei() {
			try {
				hmodel.schreibeHaushaltsroboterInCsvDatei();
	   			hview.zeigeInformationsfensterAn(
		   			"Die Haushaltsroboter wurden gespeichert!");
			}	
			catch(Exception exc){
				hview.zeigeFehlermeldungsfensterAn(
					"Unbekannter Fehler beim Speichern!");
			}
		}
	
	

		  void leseAustxtDatei(String typ){
		    	try {
		      		if("txt".equals(typ)){
		      			
		      			hmodel.leseAustxtDatei(typ);;
		      		
		      			
		      	  			hview.zeigeInformationsfensterAn(
		      	  	   			"Der Haushaltsroboter wurde gelesen!");
		      		}
		       		else{
			   			hview.zeigeInformationsfensterAn(
			   				"Noch nicht implementiert!");
			   		}
				}
				catch(IOException exc){
					hview.zeigeFehlermeldungsfensterAn(
						"IOException beim Lesen!");
				}
				catch(Exception exc){
					hview.zeigeFehlermeldungsfensterAn(
						"Unbekannter Fehler beim Lesen!");
				}
			}
		  

}
