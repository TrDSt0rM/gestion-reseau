package observer;

import facade.Systeme;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import metier.Reseau;

/**
 * Classe pour lancer les vues et leur vues controlleurs.
 */
public class VuesUi extends Application {

  private Stage fenetreListe;
  private Stage fenetreDetails;
  private Systeme monSysteme;

  @Override
  public void start(Stage primaryStage) throws Exception {
    this.fenetreListe = primaryStage;
    this.monSysteme = new Systeme();

    // Ouvrir la fenêtre de liste des réseaux
    ouvrirFenetreListe();
    ouvrirFenetreDetails(monSysteme.getCurrentReseau());
  }

  /**
   * Ouvre la fenêtre avec la liste des réseaux.
   */
  private void ouvrirFenetreListe() throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("vueListeReseauUi.fxml"));
    BorderPane root = loader.load();

    // Passez le système au contrôleur
    VueListeReseaux controller = loader.getController();
    controller.setSysteme(monSysteme);

    Scene scene = new Scene(root, 300, 500);
    fenetreListe.setTitle("Mes Réseaux");
    fenetreListe.setScene(scene);
    fenetreListe.show();
  }

  /**
   * Ouvre la fenêtre des détails d'un réseau.
   */
  public void ouvrirFenetreDetails(Reseau reseau) throws Exception {
    // Si la fenêtre existe déjà, la fermer
    if (fenetreDetails != null) {
      fenetreDetails.close();
    }

    fenetreDetails = new Stage();

    FXMLLoader loader = new FXMLLoader(getClass().getResource("vueDetailsReseauUi.fxml"));
    BorderPane root = loader.load();

    // Passez le système au contrôleur
    VueReseau controller = loader.getController();
    controller.setSysteme(monSysteme);
    controller.setReseau(reseau);

    Scene scene = new Scene(root, 500, 400);
    if (reseau == null) {
      fenetreDetails.setTitle("Détails d'un Réseau");
    } else {
      fenetreDetails.setTitle("Détails du Réseau : " + reseau.getNom());
    }
    
    fenetreDetails.setScene(scene);
    fenetreDetails.show();
  }

  /**
   * Méthode static main qui permet de lancer les vues.
   *
   * @param args les paramètres à mettre au lancement
   */
  public static void main(String[] args) {
    launch(args);
  }
}
