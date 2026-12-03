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
	private Fahrrad fahrrad;
	private static FahrradgeschaeftModel instance;
	private ArrayList<Observer> observers = new ArrayList<>();
	
	private FahrradgeschaeftModel() {}
	
	public static FahrradgeschaeftModel getInstance() {
		if (instance == null) {
			instance = new FahrradgeschaeftModel();
		}
		return instance;
	}

	public Fahrrad getFahrrad() {
		return fahrrad;
	}

	public void setFahrrad(Fahrrad fahrrad) {
		this.fahrrad = fahrrad;
		notifyObservers();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorLim factory = new ReaderFactory();
		ReaderProductLim reader = factory.factoryMethod(typ);
		String[] zeile = reader.leseAusDatei();
		setFahrrad(new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_")));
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
		for(Observer obs : observers) {
			obs.update();
		}
	}
}