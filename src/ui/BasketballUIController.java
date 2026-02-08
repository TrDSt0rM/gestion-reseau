package ui;

import basket.Action;
import basket.ActionsMultiples;
import basket.Ballon;
import basket.Deplacement;
import basket.DeplacementBallon;
import basket.GestionBasket;
import basket.GestionStrategie;
import basket.Joueur;
import basket.Passe;
import basket.Strategie;
import basket.Tir;

import java.awt.Point;
import java.net.URL;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

import Sauvegarde.ActionsMultiplesSerializable;
import Sauvegarde.DeplacementBallonSerializable;
import Sauvegarde.DeplacementSerializable;
import Sauvegarde.PasseSerializable;
import Sauvegarde.TirSerializable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Path;
import javafx.scene.text.Text;

/**
 * Classe de Contrôle de tous les boutons, listView, ect interactifs de
 * l'interface et des actions associées.
 *
 * @author Alex PLOCIENNIK
 */
public class BasketballUIController implements Initializable {

	/**
	 * Méthode permettant l'affichage de bulle informative pour l'utilisateur.
	 *
	 * @param message le message à afficher
	 * @param type    le type d'alerte (Information ou Erreur)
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

	/**
	 * Constante représentant le rayon du joueur.
	 */
	private static final double PLAYERS_RADUIS = 20.0;

	/**
	 * Constante représentant le nombre de joueur.
	 */
	private static final int NUMBER_OF_PLAYERS = 5;

	// variables fxml :
	@FXML
	private Button btnAnimer;
	@FXML
	private Button btnAnnuler;
	@FXML
	private Button btnDebut;
	@FXML
	private Button btnExporter;
	@FXML
	private Button btnImporter;
	@FXML
	private Button btnModifier;
	@FXML
	private Button btnPlay;
	@FXML
	private Button btnQuitter;
	@FXML
	private Button btnReinitialiser;
	@FXML
	private Button btnRenommer;
	@FXML
	private Button btnSupprimerStrategie;
	@FXML
	private Button btnTerminer;
	@FXML
	private CheckBox btnCheckBoxDefense;
	@FXML
	private Label labelNombreEtape;
	@FXML
	private ListView<Label> listeDeplacements;
	@FXML
	private ListView<String> listeSauvegardes;
	@FXML
	private Pane paneController;
	@FXML
	private Slider btnSliderVideo;
	@FXML
	private Spinner<Double> btnVitesseSpinner;
	@FXML
	private TextField nomStrategie;
	@FXML
	private TextField nomStrategieSelectionnee;

	/**
	 * instance de type GestionBasket afin d'utiliser les méthodes de la classe.
	 */
	private GestionBasket gestionBasket;

	/**
	 * instance de type GestionStrategie afin d'utiliser les méthodes de la classe.
	 */
	private GestionStrategie gestionStrategie;

	/**
	 * nom de la dernière stratégie sélectionnée dans la listeView.
	 */
	private String derniereStrategieSelectionnee;

	/**
	 * informations du dernier déplacement sélectionné dans la listeView.
	 */
	@SuppressWarnings("unused")
	private String dernierDeplacementSelectionne;
	
	private Set<Node> joueurs = new HashSet<Node>();

	/**
	 * Méthode exécutée au lancement de BasketballUI.java.
	 */
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {

		gestionBasket = new GestionBasket();
		gestionStrategie = new GestionStrategie();

		gestionBasket.setGestionStrategie(gestionStrategie);
		gestionBasket.setPane(paneController);
		gestionBasket.setListeDeplacement(listeDeplacements);

		gestionStrategie.setGestionBasket(gestionBasket);
		gestionStrategie.setPane(paneController);
		gestionStrategie.setLabelNombreEtape(labelNombreEtape);
		gestionStrategie.setListeDeplacement(listeDeplacements);

		activerEtatInitiale();
		derniereStrategieSelectionnee = null;
		dernierDeplacementSelectionne = "";
		btnPlay.setText("▶");

		paneController.getChildren().add(gestionBasket.creerTerrain());
		paneController.getChildren().add(gestionBasket.creerPanier());
		this.paneController.getChildren().add(gestionBasket.creerBallon().getCercle());

		// Gestion du spinner
		SpinnerValueFactory<Double> valueFactory = new SpinnerValueFactory.DoubleSpinnerValueFactory(0.1, 2.0, 1.0,
				0.1);
		btnVitesseSpinner.setValueFactory(valueFactory);
		btnVitesseSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
			actionBoutonVitesse(newValue);
		});

		// Création des cercles draggables
		for (int i = 1; i <= NUMBER_OF_PLAYERS; i++) {
			Joueur joueur = gestionBasket.creerJoueur(68, 100 + (i - 1) * 50, PLAYERS_RADUIS, i);
			paneController.getChildren().addAll(joueur.getPlayer(), joueur.getNumeroJoueur());
		}
		
		this.gestionStrategie.initialisationListe(listeSauvegardes);
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton Aide.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonAide(ActionEvent event) {
		if (gestionBasket.getEtat() == GestionBasket.ETAT.ANIMATION) {
			afficherPopupInformation("Appuyé sur le bouton ▶ pour lancer l'animation.\n"
					+ "Appuyé sur le bouton ⏸ pour mettre en pause l'animation.\n"
					+ "Appuyé sur quiiter le mode animation et revenir sur les sauvegardes (Avant de quitter il faut finir l'animation)\n");
		} else if (gestionBasket.getEtat() == GestionBasket.ETAT.CREATION) {
			afficherPopupInformation("Clic gauche enfoncé pour dessiner le déplacement du joueur.\n"
					+ "Clic droit sur un joueur pour lui faire une passe.\n"
					+ "Clic droit sur le panier pour tirer au panier.\n"
					+ "Cliquer sur le bouton Annuler pour annuler la dernière action.\n");
		} else if (gestionBasket.getEtat() == GestionBasket.ETAT.INITIALE) {
			afficherPopupInformation("Clic Gauche enfoncé pour déplacer un joueur.\n"
					+ "Clic Droit sur un joueur sur le terrain pour placer le ballon.");
		} else if (gestionBasket.getEtat() == GestionBasket.ETAT.SAUVEGARDE) {
			afficherPopupInformation("Aide Sauvegarde !");
		} else {
			afficherPopupErreur("Veuillez relancer l'application");
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton Animer.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonAnimerStrategie(ActionEvent event) {
		Strategie s = gestionStrategie.getStrategieByName(nomStrategieSelectionnee.getText());
		if (s == null) {
			afficherPopupErreur("Veuillez sélectionner une stratégie !");
		} else {
			gestionStrategie.animerStrategie(gestionStrategie.getStrategieByName(nomStrategieSelectionnee.getText()));
			activerEtatAnimationStrategie();
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton Annuler.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonAnnuler(ActionEvent event) {
		Strategie s = gestionStrategie.getStrategie();
		if (s == null) {
			afficherPopupErreur("Aucune stratégie à annuler !");
		} else {
			if (gestionStrategie.annulerDerniereAction(gestionBasket) == 0) {
				int indexDerniereInformation = listeDeplacements.getItems().size() - 1;
				listeDeplacements.getItems().remove(indexDerniereInformation);
				gestionStrategie.reafficherChemin();
				afficherPopupInformation("La dernière action a bien été annulée !");
			} else {
				afficherPopupInformation("Vous n'avez pas encore réalisé d'action !");
			}

		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnDebut.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonDebut(ActionEvent event) {
		if (gestionBasket.isAllObjectOnTerrain()) {
			gestionStrategie.creerStrategie();
			Strategie s = gestionStrategie.getStrategie();
			listeDeplacements.getItems().clear();
			Set<Joueur> joueurs = gestionBasket.getJoueurs();
			for (Joueur j : joueurs) {
				Circle p = j.getPlayer();
				double x = p.getCenterX();
				double y = p.getCenterY();
				listeDeplacements.getItems().add(new Label(p.getId() + " positionné en (" + x + ", " + y + ")"));
				s.ajouterPosition(j.getId(), new Point((int) x, (int) y));
			}
			Ballon b = gestionBasket.getBallon();
			Joueur possesseur = b.getPossesseur();
			listeDeplacements.getItems().add(new Label(possesseur.getPlayer().getId() + " a le ballon"));
			b.getCercle().toFront();
			activerEtatCreationStrategie();
		} else {
			afficherPopupErreur(
					"Veuillez placer tous les joueurs et le ballon sur le terrain.\n Si vous ne savez pas comment faire, cliquer sur le bouton Aide.");
		}

	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnExporter.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonExporter(ActionEvent event) {
		System.out.println("Exporter pressé");
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnImporter.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonImporter(ActionEvent event) {
		System.out.println("Importer pressé");
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnModifier.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonModifierStrategie(ActionEvent event) {
		Strategie s = gestionStrategie.getStrategieByName(nomStrategieSelectionnee.getText());
		if (s == null) {
			afficherPopupInformation("Veuillez sélectionner une stratégie !");
		} else {
			nomStrategie.setText(s.getNom());
			gestionStrategie.setStrategie(s);
			activerEtatCreationStrategie();
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnPlay.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonPlay(ActionEvent event) {
		if (btnPlay.getText().equals("▶")) {
			paneController.getChildren().removeIf(node -> node instanceof Path);
			btnPlay.setText("⏸");
			gestionStrategie.playAnimation();
		} else {
			btnPlay.setText("▶");
			gestionStrategie.stopAnimation();
		}

	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnQuitter.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonQuitter(ActionEvent event) {
		btnPlay.setText("▶");
		Strategie s = gestionStrategie.getStrategie();
		gestionStrategie.quitterAnimation(s);
		listeDeplacements.getItems().clear();
		gestionStrategie.afficherStrategie(s);
		activerEtatInitiale();
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton
	 * btnReinitialiser.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonReinitialiser(ActionEvent event) {
		// Supprimer tous les objets créés du pane
		paneController.getChildren().removeIf(node -> node instanceof Path);
		gestionBasket.reinitialiser();
		listeDeplacements.getItems().clear();
		labelNombreEtape.setText("Étape n°0");
		listeDeplacements.setStyle("-fx-background-color: white;");
		activerEtatInitiale();
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnRennomer.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonRenommerStrategie(ActionEvent event) {
		if (nomStrategieSelectionnee.getText() == null || nomStrategieSelectionnee.getText().equals(" ")
				|| nomStrategieSelectionnee.getText().equals("")) {
			afficherPopupErreur("Veuillez entrer un nouveau nom correcte");
		} else {
			if (gestionStrategie.modifierNomStrategie(derniereStrategieSelectionnee,
					nomStrategieSelectionnee.getText())) {
				listeSauvegardes.getItems().remove(derniereStrategieSelectionnee);
				listeSauvegardes.getItems().add(gestionStrategie.getStrategie().getNom());
				afficherPopupInformation("Le nom de la stratégie \"" + derniereStrategieSelectionnee + "\"\n"
						+ "a bien été remplacé par " + nomStrategieSelectionnee.getText());
			} else {
				afficherPopupErreur("La modification du nom n'a pas pu se faire !");
			}
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton
	 * btnSupprimerStrategie.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonSupprimerStrategie(ActionEvent event) {
		System.out.println("SupprimerStrategie pressé");
		String nomStrat = nomStrategieSelectionnee.getText();
		Strategie strat = gestionStrategie.getStrategieByName(nomStrat);
		if (strat == null) {
			afficherPopupErreur("Aucune stratégie ne porte ce nom !");
		} else {
			if (gestionStrategie.supprimerSrategie(strat)) {
				gestionBasket.reinitialiser();
				listeSauvegardes.getItems().remove(nomStrat);
				nomStrategieSelectionnee.clear();
				afficherPopupInformation("La stratégie \"" + nomStrat + "\" a bien été supprimé");
			} else {
				afficherPopupErreur("Aucune stratégie ne porte ce nom !");
			}
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le bouton btnTerminer.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionBoutonTerminer(ActionEvent event) {
		String nomStrat = nomStrategie.getText();
		if (nomStrat.equals("") || nomStrat.equals(" ")) {
			afficherPopupInformation("Veuillez donner un nom à votre stratégie !");
		} else {
			// fini la stratégie
			if (!gestionStrategie.ajouterNomStrategie(nomStrat)) {
				afficherPopupErreur("Ce nom est déjà utilisé par une autre stratégie.\n"
						+ "Veuillez choisir un autre nom pour votre stratégie.");
			} else {
				listeSauvegardes.getItems().add(nomStrat);
				afficherPopupInformation("La stratégie " + nomStrat + " a bien été sauvegardé !");

				// Supprimer tous les objets créés du pane
				paneController.getChildren().removeIf(node -> node instanceof Path);
				gestionBasket.reinitialiser();
				listeDeplacements.getItems().clear();
				nomStrategie.clear();

				labelNombreEtape.setText("Étape n°0");
				dernierDeplacementSelectionne = "";
				activerEtatSauvegardeStrategie();
			}
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur le spinner
	 * btnVitesseSpinner
	 * 
	 * @param vitesse
	 */
	@FXML
	private void actionBoutonVitesse(Double vitesse) {
		if (vitesse < 0.1 || vitesse > 2.0) {
			afficherPopupInformation("La vitesse de l'animation doit être comprise en 0,1 et 2,0 !");
		} else {
			// System.out.println("vitesse modifiée : " + vitesse);
			gestionStrategie.setVitesseAnimation(vitesse);
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur la listView
	 * ListeDeplacements.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionListeSelectionDeplacement(MouseEvent event) {
		Label label = listeDeplacements.getSelectionModel().getSelectedItem();
		if (label == null) {
			afficherPopupErreur("Déplacement non sélectionné !");
		} else {
			String d = label.getText();
			dernierDeplacementSelectionne = d;
			System.out.println("Sélection Déplacement pressé");
		}
	}

	/**
	 * Méthode exécutée lorsqu'une action est effectuée sur la listView
	 * ListeSauvegardes.
	 * 
	 * @param event : évènement levé
	 */
	@FXML
	private void actionListeSelectionSauvegarde(MouseEvent event) {
		activerEtatSauvegardeStrategie();
		String nomStrat = listeSauvegardes.getSelectionModel().getSelectedItem();
		if (nomStrat == null) {
			afficherPopupErreur("Aucune stratégie sélectionnée !");
		} else {
			// clear du paneController et de la liste des déplacements
			paneController.getChildren().removeIf(node -> node instanceof Path);
			listeDeplacements.getItems().clear();

			// Affichage de la nouvelle stratégie sélectionnée
			Strategie s = gestionStrategie.getStrategieByName(nomStrat);

			// suppression des joueurs draggables
			gestionBasket.resetJoueurs();
			for(Node n : this.joueurs) {
				paneController.getChildren().remove(n);
			}
			
			// Création des joueurs draggables
			for (int i = 1; i <= s.getJoueurs().size(); i++) {
				if(s.getJoueurById(i) != null) {
					Joueur joueur = gestionBasket.creerJoueur(s.getJoueurById(i));
					paneController.getChildren().addAll(joueur.getPlayer(), joueur.getNumeroJoueur());
					joueurs.add(joueur.getPlayer());
					joueurs.add(joueur.getNumeroJoueur());
				}
			}

			System.out.println(s.getActions().size());
			for(int i = 0; i < s.getActions().size(); i++) {
				Action action = s.getActions().get(i);
				
				if(action instanceof Passe) {
					paneController.getChildren().add(((Passe)action).getChemin());
				} else if(action instanceof Tir) {
					paneController.getChildren().add(((Tir)action).getChemin());
				} else if(action instanceof ActionsMultiples) {
					
					for(Action a : ((ActionsMultiples)action).getActions()) {
						if(a instanceof Deplacement) {
							paneController.getChildren().add(((Deplacement)a).getCheminCercle());
						} else if(a instanceof DeplacementBallon) {
							paneController.getChildren().add(((DeplacementBallon)a).getChemin());
						}
					}
				}
			}
			
			gestionStrategie.setStrategie(s);
			derniereStrategieSelectionnee = nomStrat;
			nomStrategieSelectionnee.setText(nomStrat);
			labelNombreEtape.setText("Étape n°" + s.getNombreEtapes());
			gestionStrategie.afficherStrategie(s);
		}
	}

	@FXML
	private void actionPaneController(MouseEvent event) {
		if (gestionBasket.getEtat() != GestionBasket.ETAT.CREATION) {
			activerEtatInitiale();
		}

	}

	/**
	 * Méthode gérant tous les activations/désactivations des boutons et autres
	 * éléments itéractifs pour l'état Animation.
	 */
	private void activerEtatAnimationStrategie() {
		gestionBasket.setEtat(GestionBasket.ETAT.ANIMATION);
		btnAnimer.setDisable(true);
		btnAnnuler.setDisable(true);
		btnDebut.setDisable(true);
		btnExporter.setDisable(false);
		btnImporter.setDisable(true);
		btnModifier.setDisable(true);
		btnPlay.setDisable(false);
		btnQuitter.setDisable(false);
		btnReinitialiser.setDisable(true);
		btnRenommer.setDisable(true);
		btnSupprimerStrategie.setDisable(true);
		btnTerminer.setDisable(true);
		btnCheckBoxDefense.setDisable(false);
		listeDeplacements.setDisable(false);
		listeSauvegardes.setDisable(true);
		paneController.setDisable(true);
		btnSliderVideo.setDisable(false);
		btnVitesseSpinner.setDisable(false);
		nomStrategie.setDisable(true);
		nomStrategieSelectionnee.setDisable(true);
	}

	/**
	 * Méthode gérant tous les activations/désactivations des boutons et autres
	 * éléments itéractifs pour l'état Création.
	 */
	private void activerEtatCreationStrategie() {
		gestionBasket.setEtat(GestionBasket.ETAT.CREATION);
		btnAnimer.setDisable(true);
		btnAnnuler.setDisable(false);
		btnDebut.setDisable(true);
		btnExporter.setDisable(true);
		btnImporter.setDisable(true);
		btnModifier.setDisable(true);
		btnPlay.setDisable(true);
		btnQuitter.setDisable(true);
		btnReinitialiser.setDisable(false);
		btnRenommer.setDisable(true);
		btnSupprimerStrategie.setDisable(true);
		btnTerminer.setDisable(false);
		btnCheckBoxDefense.setDisable(true);
		listeDeplacements.setDisable(false);
		listeSauvegardes.setDisable(true);
		paneController.setDisable(false);
		btnSliderVideo.setDisable(true);
		btnVitesseSpinner.setDisable(true);
		nomStrategie.setDisable(false);
		nomStrategieSelectionnee.setDisable(true);
	}

	/**
	 * Méthode gérant tous les activations/désactivations des boutons et autres
	 * éléments itéractifs pour l'état initiale.
	 */
	private void activerEtatInitiale() {
		gestionBasket.setEtat(GestionBasket.ETAT.INITIALE);
		btnAnimer.setDisable(true);
		btnAnnuler.setDisable(true);
		btnDebut.setDisable(false);
		btnExporter.setDisable(true);
		btnImporter.setDisable(false);
		btnModifier.setDisable(true);
		btnPlay.setDisable(true);
		btnQuitter.setDisable(true);
		btnReinitialiser.setDisable(false);
		btnRenommer.setDisable(true);
		btnSupprimerStrategie.setDisable(true);
		btnTerminer.setDisable(true);
		btnCheckBoxDefense.setDisable(true);
		listeDeplacements.setDisable(true);
		listeSauvegardes.setDisable(false);
		paneController.setDisable(false);
		btnSliderVideo.setDisable(true);
		btnVitesseSpinner.setDisable(true);
		nomStrategie.setDisable(true);
		nomStrategieSelectionnee.setDisable(true);
	}

	/**
	 * Méthode gérant tous les activations/désactivations des boutons et autres
	 * éléments itéractifs pour l'état Sauvegarde.
	 */
	private void activerEtatSauvegardeStrategie() {
		gestionBasket.setEtat(GestionBasket.ETAT.SAUVEGARDE);
		btnAnimer.setDisable(false);
		btnAnnuler.setDisable(true);
		btnDebut.setDisable(true);
		btnExporter.setDisable(false);
		btnImporter.setDisable(false);

		btnModifier.setDisable(false);
		btnPlay.setDisable(true);
		btnQuitter.setDisable(true);
		btnReinitialiser.setDisable(true);
		btnRenommer.setDisable(false);
		btnSupprimerStrategie.setDisable(false);
		btnTerminer.setDisable(true);
		btnCheckBoxDefense.setDisable(true);
		listeDeplacements.setDisable(true);
		listeSauvegardes.setDisable(false);
		paneController.setDisable(false);
		btnSliderVideo.setDisable(true);
		btnVitesseSpinner.setDisable(true);
		nomStrategie.setDisable(true);
		nomStrategieSelectionnee.setDisable(false);
	}

}