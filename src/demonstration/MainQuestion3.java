package demonstration;

import facade.Systeme;
import java.util.List;
import verification.ErreurReseau;

/**
 * Classe main pour faire la démonstration de la question 3.
 *
 * @author alex.plociennik
 */
public class MainQuestion3 {

  /**
   * méthode qui lance la démonstration.
   *
   * @param args les paramètres d'entrés
   */
  public static void main(String[] args) {

    System.out.println("===== Début de la démonstration question 3 =====");
    System.out.println();

    System.out.println("Création de la façade");
    System.out.println("création de la facade");
    Systeme monSyteme = new Systeme();
    if (monSyteme != null) {
      System.out.println("facade créé avec succès !");
    }

    System.out.println();
    System.out.println("configuration de l'usine réseau avec comme masque : 24 "
        + "et adresse IP du premier appareil : 5");
    if (monSyteme.modifierMasqueUsineReseau(24)
        && monSyteme.modifierPremiereAdresseIpAppareilUsineReseau(5)) {
      System.out.println("configuration réalisé avec succès");
    }

    System.out.println();
    System.out.println("Création d'un réseau pour une salle de tp avec pour nom Salle TP1, "
        + "adresse [192.18.1.0] et avec 5 machines.");
    String nomReseau = "Salle TP1";
    Integer[] adresse = new Integer[] {192, 18, 1, 0};
    int nombreMachine = 5;
    List<ErreurReseau> mesErreursReseau1 =
        monSyteme.ajouterReseauSalleTp(nomReseau, adresse, nombreMachine);
    if (mesErreursReseau1.size() == 1
        && mesErreursReseau1.get(0).equals(ErreurReseau.AUCUNE_ERREUR)) {
      System.out.println("Salle TP1 créée avec succès");
    } else {
      for (ErreurReseau err : mesErreursReseau1) {
        System.out.println(err.toString());
      }
    }

    System.out.println();
    System.out.println("Création d'un réseau classique avec pour nom Reseau entreprise, "
        + "adresse [192.52.1.0], avec 2 switchs et avec 10 machines.");
    String nomReseau2 = "Reseau entreprise";
    Integer[] adresse2 = new Integer[] {192, 18, 2, 0};
    int nombreMachine2 = 10;
    int nombreSwitch2 = 2;
    List<ErreurReseau> mesErreursReseau2 =
        monSyteme.ajouterReseau(nomReseau2, adresse2, nombreSwitch2, nombreMachine2);
    if (mesErreursReseau2.size() == 1
        && mesErreursReseau2.get(0).equals(ErreurReseau.AUCUNE_ERREUR)) {
      System.out.println("Reseau entreprise créée avec succès");
    } else {
      for (ErreurReseau err : mesErreursReseau2) {
        System.out.println(err.toString());
      }
    }
    
    System.out.println();
    System.out.println("Création d'un réseau classique avec pour nom Reseau bateau, "
        + "adresse 192.18.3.256, avec aucun switch et aucune machine.");
    String nomReseau3 = "Reseau bateau";
    Integer[] adresse3 = new Integer[] {192, 18, 2, 256};
    int nombreMachine3 = 0;
    int nombreSwitch3 = 0;
    List<ErreurReseau> mesErreursReseau3 =
        monSyteme.ajouterReseau(nomReseau3, adresse3, nombreSwitch3, nombreMachine3);
    if (mesErreursReseau3.size() == 1
        && mesErreursReseau3.get(0).equals(ErreurReseau.AUCUNE_ERREUR)) {
      System.out.println("Reseau entreprise créée avec succès");
    } else {
      for (ErreurReseau err : mesErreursReseau3) {
        System.out.println(err.toString());
      }
    }

  }

}
