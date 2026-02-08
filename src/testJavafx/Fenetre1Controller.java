package testJavafx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Fenetre1Controller {

  @FXML
  private Label labelTitre;

  @FXML
  private Button btnOuvrir;

  @FXML
  private void initialize() {
    labelTitre.setText("Bienvenue dans la fenêtre principale");
  }

  @FXML
  private void ouvrirFenetre2() {
    System.out.println("fenetre2 ouverte");
  }
}
