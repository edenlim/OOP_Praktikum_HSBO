package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsLim.ReaderCreatorLim;
import fileCreatorsLim.ReaderFactory;
import fileCreatorsLim.ReaderProductLim;


public class FahrradgeschaeftModel {
	// speichert temporaer ein Objekt vom Typ Fahrrad
	private Fahrrad fahrrad;

	public Fahrrad getFahrrad() {
		return fahrrad;
	}

	public void setFahrrad(Fahrrad fahrrad) {
		this.fahrrad = fahrrad;
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorLim factory = new ReaderFactory();
		ReaderProductLim reader = factory.createProduct(typ);
		String[] zeile = reader.leseAusDatei();
		this.fahrrad = new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_"));
		reader.schliesseDatei();
		
//		BufferedReader ein = new BufferedReader(new FileReader("Fahrrad.csv"));
//		String[] zeile = ein.readLine().split(";");
//		this.fahrrad = new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_"));
//		ein.close();
	}
	
	public void schreibeFahrraederInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
		aus.write(fahrrad.gibFahrradZurueck(';'));
		aus.close();
	}
}