package fileCreatorsLim;

import java.io.IOException;

public class ReaderFactory extends ReaderCreatorLim {

	@Override
	public ReaderProductLim createProduct(String typ) throws IOException {
		// TODO Auto-generated method stub
		if("csv".equals(typ)) {
			return new CsvReader();
		} else if ("txt".equals(typ)) {
			return new TxtReader();
		}
		return null;
	}

}
