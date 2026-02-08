package observer;

import facade.Systeme;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import metier.Reseau;

/**
 * Vue controller pour vuListeReseauUi.fxml.
 *
 * @author alex.plociennik
 * @see vuListeReseauUi.fxml
 */
public class VueListeReseaux implements Observer {

  /**
   * Méthode permettant l'affichage de bulle informative pour l'utilisateur.
   *
   * @param message le message à afficher
   * @param type le type d'alerte (Information ou Erreur)
   */
  private void afficherPopup(String message, AlertType type) {
    Alert alert = new Alert(type);
    if (type == AlertType.ERROR) {
      alert.setTitle("Erreur");
    } else {
      alert.setTitle("Information");
    }
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.setResizable(true);
    alert.showAndWait();
  }

  /**
   * Méthode qui créé une popup Erreur.
   *
   * @param message le message à écrire dans la popup
   */
  private void afficherPopupErreur(String message) {
    this.afficherPopup(message, AlertType.ERROR);
  }

  /**
   * Méthode qui créé une popup Information.
   *
   * @param message le message à écrire dans la popup
   */
  private void afficherPopupInformation(String message) {
    this.afficherPopup(message, AlertType.INFORMATION);
  }

  @FXML
  private ListView<String> listeReseaux;

  @FXML
  private Button btnAjouter;

  @FXML
  private Button btnVoirDetails;

  private Systeme monSysteme;

  /**
   * Méthode qui se lance au lancement des vues.
   */
  @FXML
  public void initialize() {

  }

  /**
   * Set le systeme afin d'avoir la même instance entre les vues.
   *
   * @param systeme la facade à rattacher au controller de vue
   */
  public void setSysteme(Systeme systeme) {
    this.monSysteme = systeme;
    monSysteme.detach(this);
    monSysteme.attach(this);

  }

  /**
   * Met à jour la liste des noms de réseau.
   */
  public void afficherListeNomReseau() {
    listeReseaux.getItems().clear();
    for (Reseau reseau : monSysteme.getMesReseaux()) {
      listeReseaux.getItems().add(reseau.getNom());
    }
  }


  /**
   * Méthode exécutée lorsqu'une action est effectuée sur la listView ListeSauvegardes.
   *
   * @param event : évènement levé
   */
  @FXML
  private void actionListeReseaux(MouseEvent event) {
    boolean reseauTrouve = false;
    String nomReseauSelectionne = listeReseaux.getSelectionModel().getSelectedItem();
    if (nomReseauSelectionne == null) {
      afficherPopupErreur("Aucun réseau sélectionné !");
    } else {
      for (Reseau reseau : monSysteme.getMesReseaux()) {
        if (reseau.getNom().equals(nomReseauSelectionne)) {
          monSysteme.setCurrentReseau(reseau);
          reseauTrouve = true;
        }
      }
      if (! reseauTrouve) {
        afficherPopupErreur("Aucun réseau sélectionné n'existe pas !");
      }
    }
  }


  /**
   * méthode qui ajoute un réseau.
   */
  @FXML
  public void ajouterReseau() {
    monSysteme.modifierMasqueUsineReseau(24);
    Integer[] adresse = new Integer[]{192, 18, 1, 0};
    Integer[] adresse2 = new Integer[]{192, 18, 2, 0};
    monSysteme.ajouterReseauSalleTp("Salle TP A", adresse, 5);
    monSysteme.ajouterReseau("Reseau Entreprise", adresse2, 2, 7);
    monSysteme.Notify();
  }

  /**
   * méthode qui affiche les détails d'un réseau.
   */
  @FXML
  public void voirDetails() {
    monSysteme.Notify();
  }

  @Override
  public void update() {
    afficherListeNomReseau();
  }
}
