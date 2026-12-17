package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import fileCreatorsLim.ReaderCreatorLim;
import fileCreatorsLim.ReaderFactory;
import fileCreatorsLim.ReaderProductLim;
import observe.Observable;
import observe.Observer;

public class FahrradgeschaeftModel implements Observable {
	// speichert temporaer ein Objekt vom Typ Fahrrad
	private ArrayList<Fahrrad> fahrraeder = new ArrayList<>();
	private static FahrradgeschaeftModel instance;
	private ArrayList<Observer> observers = new ArrayList<>();

	private FahrradgeschaeftModel() {
	}

	public static FahrradgeschaeftModel getInstance() {
		if (instance == null) {
			instance = new FahrradgeschaeftModel();
		}
		return instance;
	}

	public ArrayList<Fahrrad> getFahrraeder() {
		return fahrraeder;
	}

	public void addFahrrad(Fahrrad fahrrad) {
		this.fahrraeder.add(fahrrad);
		notifyObservers();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorLim factory = new ReaderFactory();
		ReaderProductLim reader = factory.factoryMethod(typ);
		String[] zeile = reader.leseAusDatei();
		while(zeile != null) {
			addFahrrad(new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_")));
			zeile = reader.leseAusDatei();
		}
		reader.schliesseDatei();
	}

	public void schreibeFahrraederInCsvDatei() throws IOException {
		if(fahrraeder.isEmpty()) {
			return;
		}
		BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
		for(Fahrrad fahrrad : fahrraeder) {
			aus.write(fahrrad.gibFahrradZurueck(';'));
		}
		aus.close();
	}
	
	public void schreibeFahrraederInTxtDatei() throws IOException {
		if(fahrraeder.isEmpty()) {
			return;
		}
		BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.txt", true));
		for(Fahrrad fahrrad : fahrraeder) {
			aus.write(fahrrad.getName());
			aus.newLine();
			
			aus.write(fahrrad.getRahmennummer());
			aus.newLine();
			
			aus.write(fahrrad.getFahrradtyp());
			aus.newLine();
			
			aus.write(fahrrad.getDamenHerrenKinder());
			aus.newLine();
			
			aus.write(fahrrad.getGroessenAlsString('_'));
			aus.newLine();
		}
		aus.close();
	}

	@Override
	public void addObserver(Observer obs) {
		// TODO Auto-generated method stub
		observers.add(obs);
	}

	@Override
	public void removeObserver(Observer obs) {
		// TODO Auto-generated method stub
		observers.remove(obs);
	}

	@Override
	public void notifyObservers() {
		// TODO Auto-generated method stub
		for (Observer obs : observers) {
			obs.update();
		}
	}
}