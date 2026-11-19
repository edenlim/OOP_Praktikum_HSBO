package fileCreatorsLim;

import java.io.IOException;

public abstract class ReaderCreatorLim {
	public abstract ReaderProductLim createProduct(String typ) throws IOException;
}
