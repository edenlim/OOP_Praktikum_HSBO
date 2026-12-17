package gui.guiFahrraederGeschaeft;

import business.*;
import javafx.stage.Stage;
import java.io.IOException;

public class FahrradgeschaeftControl {
	private FahrradgeschaeftModel fahrradgeschaeftModel;
	private FahrradgeschaeftView fahrradgeschaeftView;

	public FahrradgeschaeftControl(Stage primaryStage) {
		this.fahrradgeschaeftModel = FahrradgeschaeftModel.getInstance();
		this.fahrradgeschaeftView = new FahrradgeschaeftView(this, this.fahrradgeschaeftModel, primaryStage);
	}

	void nehmeFahrradAuf() {
		try {
			fahrradgeschaeftModel.addFahrrad(new Fahrrad(fahrradgeschaeftView.txtName.getText(),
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
			fahrradgeschaeftModel.leseAusDatei(typ);

			if ("csv".equals(typ)) {
				fahrradgeschaeftView.zeigeInformationsfensterAn("Datei aus CSV ausgelesen!");
			} else {
				fahrradgeschaeftView.zeigeInformationsfensterAn("Datei aus TXT ausgelesen!");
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
			fahrradgeschaeftView.zeigeInformationsfensterAn("Die Fahrraeder wurden in CSV gespeichert!");
		} catch (IOException exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}
	
	void schreibeFahrraederInTxtDatei() {
		try {
			fahrradgeschaeftModel.schreibeFahrraederInTxtDatei();
			fahrradgeschaeftView.zeigeInformationsfensterAn("Die Fahrraeder wurden in TXT gespeichert!");
		} catch (IOException exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			fahrradgeschaeftView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}
}
