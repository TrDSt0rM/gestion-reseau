package demonstration;

import facade.Systeme;
import java.util.List;
import verification.ErreurReseau;

/**
 * Classe main pour faire la démonstration de la question 5.
 *
 * @author alex.plociennik
 */
public class MainQuestion5 {

  /**
   * méthode qui lance la démonstration.
   *
   * @param args les paramètres d'entrés
   */
  public static void main(String[] args) {

    System.out.println("===== Début de la démonstration question 5 =====");
    System.out.println();

    System.out.println("création de la facade");
    Systeme monSyteme = new Systeme();
    if (monSyteme != null) {
      System.out.println("facade créé avec succès !");
    }

    System.out.println();
    System.out.println("modification du masque et de l'adresse IP du premier appareil");
    if (monSyteme.modifierMasqueUsineReseau(24)
        && monSyteme.modifierPremiereAdresseIpAppareilUsineReseau(5)) {
      System.out.println("masque et adresse IP modifiés avec succès");
    }

    System.out.println();
    System.out.println("Affichage des réseaux avec le premier visiteur : ");

    if (monSyteme.getMesReseaux().isEmpty()) {
      System.out.println(monSyteme.getMesReseaux().toString());
      System.out.println("aucun réseau pour le moment");
    } else {
      monSyteme.afficherReseau();
    }

    System.out.println();
    System.out.println("Création d'un réseau pour une salle de tp avec pour nom Salle TP1, "
        + "adresse [192.18.1.0] et avec 5 machines.");
    String nomReseau = "Salle TP1";
    Integer[] adresse = new Integer[] {192, 18, 1, 0};
    int nombreMachine = 5;
    List<ErreurReseau> mesErreursReseau1 =
        monSyteme.ajouterReseauSalleTp(nomReseau, adresse, nombreMachine);
    for (ErreurReseau err : mesErreursReseau1) {
      System.out.println(err.toString());
    }

    System.out.println("Création d'un réseau classique avec pour nom batiment info, "
        + "adresse [192.52.1.0], avec 2 switchs et avec 10 machines.");
    String nomReseau2 = "batiment info";
    Integer[] adresse2 = new Integer[] {192, 18, 2, 0};
    int nombreMachine2 = 10;
    int nombreSwitch2 = 2;
    List<ErreurReseau> mesErreursReseau2 =
        monSyteme.ajouterReseau(nomReseau2, adresse2, nombreSwitch2, nombreMachine2);
    for (ErreurReseau err : mesErreursReseau2) {
      System.out.println(err.toString());
    }

    if (monSyteme.getMesReseaux().isEmpty()) {
      System.out.println("Erreur lors de la création des réseaux");
    } else {
      System.out.println("les réseaux ont été créé avec succès");
    }

    System.out.println();
    System.out.println("Affichage des réseaux avec le premier visiteur : ");

    if (monSyteme.getMesReseaux().isEmpty()) {
      System.out.println("aucun réseau pour le moment");
    } else {
      System.out.println(monSyteme.afficherReseau());
    }

    System.out.println();
    System.out.println("Affichage des réseaux avec le deuxième visiteur : ");

    if (monSyteme.getMesReseaux().isEmpty()) {
      System.out.println("aucun réseau pour le moment");
    } else {
      System.out.println(monSyteme.afficherReseauBis());
    }
  }

}
