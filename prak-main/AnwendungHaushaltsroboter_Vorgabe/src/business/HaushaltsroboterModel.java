package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsNammoura.ConcreteCreatorA;
import fileCreatorsNammoura.ConcreteCreatorB;
import fileCreatorsNammoura.ReaderCreatorNammoura;
import fileCreatorsNammoura.ReaderProductNammoura;

public class HaushaltsroboterModel {

	
	
	private Haushaltsroboter haushaltsroboter;

	public Haushaltsroboter getHaushaltsroboter() {
		return haushaltsroboter;
	}

	public void setHaushaltsroboter(Haushaltsroboter haushaltsroboter) {
		this.haushaltsroboter = haushaltsroboter;
	}
	
	
	
	
	
	
	 public void leseAusDatei(String typ) throws IOException{
		 
		 
		 
		 ReaderCreatorNammoura rc=new ConcreteCreatorA();
		 ReaderProductNammoura rp=rc.factoryMethod();
		 String[] zeile = rp.leseAusDatei();
		 this.haushaltsroboter = new Haushaltsroboter(zeile[0], 
				 Float.parseFloat(zeile[1]), 
				 zeile[2], 
				 zeile[3], 
				 zeile[4].split("_"));
  				rp.schliesseDatei();
  	  			
		 
		 
		 
		 
	 }
	 
	 
	 
	 
	 
	public void schreibeHaushaltsroboterInCsvDatei() throws IOException {
		 
		 
		 
		 BufferedWriter aus 
			= new BufferedWriter(new FileWriter("HaushaltsroboterAusgabe.csv", true));
		aus.write(haushaltsroboter.gibHaushaltsroboterZurueck(';'));
		aus.close();
		 
		 
		 
		 
	 }
	
	

	 public void leseAustxtDatei(String typ) throws IOException{
		 
		 
		 
		 ReaderCreatorNammoura rc=new ConcreteCreatorB();
		 ReaderProductNammoura rp=rc.factoryMethod();
		 String[] zeile = rp.leseAusDatei();
		 this.haushaltsroboter = new Haushaltsroboter(zeile[0], 
				 Float.parseFloat(zeile[1]), 
				 zeile[2], 
				 zeile[3], 
				 zeile[4].split("_"));
 				rp.schliesseDatei();
 	  			
		 
		 
		 
		 
	 }
	
	
	
	
	
}
