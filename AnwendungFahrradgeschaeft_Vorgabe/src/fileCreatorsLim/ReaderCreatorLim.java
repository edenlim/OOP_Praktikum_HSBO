package fileCreatorsLim;

import java.io.IOException;

public abstract class ReaderCreatorLim {
	public abstract ReaderProductLim factoryMethod(String typ) throws IOException;
}
