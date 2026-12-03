package main;

import gui.guiFahrraederGeschaeft.FahrradgeschaeftControl;
import gui.guiFahrraederUndZubehoer.FahrraederUndZubehoerControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	// Pratikum 2 (Fabrikmethode): Variante B (ConcreteCreatorAB)
	// Pratikum 3 (Singleton/Observer): View als Observer
	
	@Override
	public void start(Stage primaryStage) {
		new FahrradgeschaeftControl(primaryStage);
		Stage secondaryStage = new Stage();
		new FahrraederUndZubehoerControl(secondaryStage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
