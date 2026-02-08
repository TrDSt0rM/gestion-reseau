package observer;

import facade.Systeme;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import metier.Reseau;

/**
 * Vue controller pour vuDetailsReseauUI.fxml.
 *
 * @author alex.plociennik
 * @see vuDetailsReseau.fxml
 */
public class VueReseau implements Observer {
  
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
  private Label lblTitre;

  @FXML
  private TextField txtNom;

  @FXML
  private TextField txtAdresseIp;

  @FXML
  private TextField txtMasque;

  @FXML
  private TextField txtPasserelle;

  @FXML
  private TextField txtNombreHotes;

  private Reseau reseau;

  private Systeme monSysteme;


  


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

  @FXML
  private void initialize() {

  }

  /**
   * initialise le réseau.
   *
   * @param reseau le réseau initiale
   */
  public void setReseau(Reseau reseau) {
    this.reseau = reseau;
    afficherDetails();
  }

  private void afficherDetails() {
    if (reseau != null) {
      lblTitre.setText("Détails du Réseau : " + reseau.getNom());
      txtNom.setText(reseau.getNom());
      txtAdresseIp.setText(reseau.getAdresseText());
      txtMasque.setText(reseau.getMasqueSousReseau().toString());
      txtPasserelle.setText(reseau.getPasserelle().toString());
      txtNombreHotes.setText(String.valueOf(reseau.getLesMachines().size()));
    }
  }


  @FXML
  private void enregistrer() {
    if (reseau != null) {
      reseau.setNom(txtNom.getText());
    }
  }

  @Override
  public void update() {
    setReseau(monSysteme.getCurrentReseau());
  }

}
