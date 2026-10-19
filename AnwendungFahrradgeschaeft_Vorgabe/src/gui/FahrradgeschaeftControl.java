package gui;

import business.*;
import javafx.stage.Stage;
import java.io.IOException;

public class FahrradgeschaeftControl {
	private FahrradgeschaeftModel fahrradgeschaeftModel;
	private FahrradgeschaeftView fahrradgeschaeftView;

	public FahrradgeschaeftControl(Stage primaryStage) {
		this.fahrradgeschaeftModel = new FahrradgeschaeftModel();
		this.fahrradgeschaeftView = new FahrradgeschaeftView(this, this.fahrradgeschaeftModel, primaryStage);
	}

	void nehmeFahrradAuf() {
		try {
			fahrradgeschaeftModel.setFahrrad(new Fahrrad(fahrradgeschaeftView.txtName.getText(),
					fahrradgeschaeftView.txtRahmennummer.getText(), fahrradgeschaeftView.txtFahrradtyp.getText(),
					fahrradgeschaeftView.txtDamenHerrenKinder.getText().charAt(0),
					fahrradgeschaeftView.txtGroessen.getText().split(";")));
			fahrradgeschaeftView.zeigeInformationsfensterAn("Das Fahrrad wurde aufgenommen!");
		} catch (Exception exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	void leseAusDatei(String typ) {
		try {
			if ("csv".equals(typ)) {
				fahrradgeschaeftModel.leseAusDatei(typ);
				fahrradgeschaeftView.zeigeInformationsfensterAn("Datei ausgelesen!");

			} else {
				fahrradgeschaeftView.zeigeInformationsfensterAn("Noch nicht implementiert!");
			}
		} catch (IOException exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	void schreibeFahrraederInCsvDatei() {
		try {
			fahrradgeschaeftModel.schreibeFahrraederInCsvDatei();
			fahrradgeschaeftView.zeigeInformationsfensterAn("Die Fahrraeder wurden gespeichert!");
		} catch (IOException exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}
}
