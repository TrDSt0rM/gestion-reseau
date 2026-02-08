package demonstration;

import constructeur.UsineReseau;
import metier.Reseau;

/**
 * Classe main pour faire la démonstration de la question 1.
 *
 * @author alex.plociennik
 */
public class MainQuestion1 {

  /**
   * méthode qui lance la démonstration.
   *
   * @param args les paramètres d'entrés
   */
  public static void main(String[] args) {

    System.out.println("===== Début de la démonstration question 1 =====");
    System.out.println();

    System.out.println("Création de l'usine réseau");
    UsineReseau monUsineReseau = new UsineReseau();
    System.out.println("Usine de réseaux créée -> masque : " + monUsineReseau.getMonMasque()
        + " & premierIP : " + monUsineReseau.getIpPremierAppareil());

    System.out.println("Configuration du masque de sous réseau à 16 et de la premierè IP à 20");
    monUsineReseau.setMonMasque(16);
    monUsineReseau.setIpPremierAppareil(20);
    System.out.println("Usine de réseaux configurées -> masque : " + monUsineReseau.getMonMasque()
        + " & premierIP : " + monUsineReseau.getIpPremierAppareil());
    System.out.println();
    System.out.println("Création d'un réseau pour une salle de tp avec pour nom Salle TP1, "
        + "adresse [192.18.1.0] et avec 5 machines.");
    String nomReseau = "Salle TP1";
    Integer[] adresse = new Integer[] {192, 18, 1, 0};
    int nombreMachine = 5;
    Reseau leReseau = monUsineReseau.createSalleTp(nomReseau, adresse, nombreMachine);

    if (leReseau != null) {
      System.out.println("Reseau créé avec succès !");
    } else {
      System.out.println("Erreur lors de la création du réseau");
    }

    System.out.println("Voici le réseau " + leReseau.getNom() + " :");
    System.out.println("  Adresse... : " + leReseau.getAdresseText());
    System.out.println("  Masque.... : " + leReseau.getMasqueSousReseau());
    System.out.println("  Passerelle : " + leReseau.getPasserelle());
    System.out.println("  nbSwitch.. : " + leReseau.getLesSwitchs().size());
    System.out.println("  nbMachine. : " + leReseau.getLesMachines().size());

    System.out.println("Configuration du masque de sous réseau à 25 et de la premierè IP à 5");
    monUsineReseau.setMonMasque(25);
    monUsineReseau.setIpPremierAppareil(5);

    System.out.println();
    System.out.println("Création d'un réseau classique avec pour nom batiment info, "
        + "adresse [192.52.1.0], avec 2 switchs et avec 10 machines.");
    System.out.println("Création d'un autre réseau classique avec pour nom batiment lettre, "
        + "adresse [255.255.1.0], avec 5 switchs et avec 40 machines.");
    System.out.println();

    String nomReseau2 = "batiment info";
    Integer[] adresse2 = new Integer[] {192, 52, 1, 0};
    int nombreMachine2 = 10;
    int nombreSwitch2 = 2;
    Reseau leReseau2 =
        monUsineReseau.createReseau(nomReseau2, adresse2, nombreSwitch2, nombreMachine2);
    
    if (leReseau2 != null) {
      System.out.println("Reseau créé avec succès !");
    } else {
      System.out.println("Erreur lors de la création du réseau");
    }

    System.out.println("Voici le réseau " + leReseau2.getNom() + " :");
    System.out.println("  Adresse... : " + leReseau2.getAdresseText());
    System.out.println("  Masque.... : " + leReseau2.getMasqueSousReseau());
    System.out.println("  Passerelle : " + leReseau2.getPasserelle());
    System.out.println("  nbSwitch.. : " + leReseau2.getLesSwitchs().size());
    System.out.println("  nbMachine. : " + leReseau2.getLesMachines().size());

    String nomReseau3 = "batiment lettre";
    Integer[] adresse3 = new Integer[] {255, 255, 1, 0};
    int nombreMachine3 = 40;
    int nombreSwitch3 = 5;
    Reseau leReseau3 =
        monUsineReseau.createReseau(nomReseau3, adresse3, nombreSwitch3, nombreMachine3);

    System.out.println();
    if (leReseau3 != null) {
      System.out.println("Reseau créé avec succès !");
    } else {
      System.out.println("Erreur lors de la création du réseau");
    }

    System.out.println("Voici le réseau " + leReseau3.getNom() + " :");
    System.out.println("  Adresse... : " + leReseau3.getAdresseText());
    System.out.println("  Masque.... : " + leReseau3.getMasqueSousReseau());
    System.out.println("  Passerelle : " + leReseau3.getPasserelle());
    System.out.println("  nbSwitch.. : " + leReseau3.getLesSwitchs().size());
    System.out.println("  nbMachine. : " + leReseau3.getLesMachines().size());
  }
}
