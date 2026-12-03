package gui.guiFahrraederUndZubehoer;
import business.FahrradgeschaeftModel;
import javafx.stage.Stage;
public class FahrraederUndZubehoerControl {	
	private FahrraederUndZubehoerView fahrraederUndZubehoerView;
	private FahrradgeschaeftModel fahrradgeschaeftModel;
	
	public FahrraederUndZubehoerControl(Stage primaryStage){
		this.fahrradgeschaeftModel = FahrradgeschaeftModel.getInstance();
		this.fahrraederUndZubehoerView = new FahrraederUndZubehoerView(this, primaryStage, fahrradgeschaeftModel);
	}
}
