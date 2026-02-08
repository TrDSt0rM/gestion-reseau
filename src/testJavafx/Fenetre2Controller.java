package testJavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Fenetre2Controller {

  @FXML
  private Label labelTitre;

  @FXML
  private TextField textField;

  @FXML
  private Button btnFermer;

  @FXML
  private Label labelResultat;

  @FXML
  private void initialize() {
    labelTitre.setText("Ceci est la deuxième fenêtre");
  }

  @FXML
  private void afficherTexte() {
    String texte = textField.getText();
    labelResultat.setText("Vous avez saisi : " + texte);
  }

  @FXML
  private void fermerFenetre() {
    Stage stage = (Stage) btnFermer.getScene().getWindow();
    stage.close();
  }
}
