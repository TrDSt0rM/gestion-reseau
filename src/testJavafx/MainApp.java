package testJavafx;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

  @Override
  public void start(Stage primaryStage) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("Fenetre1.fxml"));
      Parent root = loader.load();

      Scene scene = new Scene(root);
      primaryStage.setTitle("Fenêtre Principale");
      primaryStage.setScene(scene);
      primaryStage.show();
      
      ouvrirFenetre2();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void ouvrirFenetre2() {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("Fenetre2.fxml"));
      Parent root = loader.load();

      Stage stage = new Stage();
      stage.setTitle("Fenêtre Secondaire");
      stage.setScene(new Scene(root));
      stage.show();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
  
  public static void main(String[] args) {
    launch(args);
  }
}
