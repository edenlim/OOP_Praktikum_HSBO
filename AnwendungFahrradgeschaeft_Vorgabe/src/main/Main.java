package main;

import gui.FahrradgeschaeftControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	// Pratikum 2 (Fabrikmethode): Variante B (ConcreteCreatorAB) 
	
	@Override
	public void start(Stage primaryStage) {
		new FahrradgeschaeftControl(primaryStage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
