package fileCreatorsLim;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TxtReader extends ReaderProductLim {
	private BufferedReader ein;
	
	public TxtReader() throws IOException{
		this.ein = new BufferedReader(new FileReader("Fahrrad.txt"));
	}
	
	@Override
	public String[] leseAusDatei() throws IOException {
		String[] ergebnisZeile = new String[5];
		int i = 0;
		while(i < ergebnisZeile.length) {
			String zeile = ein.readLine();
			if (zeile == null) {
				return null;
			}
			ergebnisZeile[i] = zeile;
			i++;
		}
		return ergebnisZeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		// TODO Auto-generated method stub
		ein.close();
	}

}
