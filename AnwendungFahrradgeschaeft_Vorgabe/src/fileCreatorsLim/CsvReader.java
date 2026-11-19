package fileCreatorsLim;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvReader extends ReaderProductLim {
	private BufferedReader ein;
	
	public CsvReader() throws IOException{
		this.ein = new BufferedReader(new FileReader("Fahrrad.csv"));
	}
	
	@Override
	public String[] leseAusDatei() throws IOException {
		// TODO Auto-generated method stub
		return ein.readLine().split(";");
	}

	@Override
	public void schliesseDatei() throws IOException {
		// TODO Auto-generated method stub
		ein.close();
	}

}
