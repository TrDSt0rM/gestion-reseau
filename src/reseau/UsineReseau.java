package reseau;

import java.util.HashSet;
import java.util.Set;

/**
 * Classe Factory pour la classe Reseau.
 *
 * @author alex.plociennik
 */
public class UsineReseau {

  /**
   * nombre d'octet que contient une adresse IP V4.
   */
  private static int tailleAdresseIPV4 = 4;

  /**
   * variable globale du masque de sous réseau selon la notation CIDR.
   */
  private static Integer masqueCIDR = 24;

  /**
   * variable globale de l'octet de l'adresse passerelle en base 10.
   */
  private static Integer adressePasserelle = 1;

  /**
   * 
   */
  private UsineReseau monUsine = null;

  /**
   * Ensemble de tous les réseaux créés.
   */
  private Set<Reseau> mesReseaux;

  /**
   * Renvoie une copie du set des réseaux.
   *
   * @return une copie du set des réseaux
   */
  public Set<Reseau> getMesReseaux() {
    Set<Reseau> mesReseauxCopies = new HashSet<Reseau>();
    mesReseauxCopies.addAll(mesReseaux);
    return mesReseauxCopies;
  }

  /**
   * Créer l'adresse du réseau à partir du nombre de réseau créer.
   *
   * @return la chaîne de caractères qui représente l'adresse du réseau.
   */
  private Integer[] creerAdresseReseau() {
    Integer[] adresseReseau = new Integer[tailleAdresseIPV4];
    adresseReseau[0] = 255;
    adresseReseau[1] = 255;
    adresseReseau[2] = 255;
    adresseReseau[3] = mesReseaux.size();
    return adresseReseau;
  }

  /**
   * Méthode pour créer un nombre N de machines rattachées à un switch.
   *
   * @param nombreMachine le nombre de machines que l'on souhaite créer
   * @param ipPremiereMachine le premier numero de la machine
   * @param leSwitch le switch auquel seront rattachées les machines
   * @return le set de machine créée
   */
  private Set<Machine> createMachines(int nombreMachine, int ipPremiereMachine, Switch leSwitch) {
    Set<Machine> lesMachines = new HashSet<Machine>();
    for (int i = 0; i < nombreMachine; i++) {
      Machine maMachine = new Machine(128 + i, leSwitch);
      lesMachines.add(maMachine);
    }
    return lesMachines;
  }

  /**
   * 
   * @param adresseReseau
   * @return
   */
  private boolean adresseReseauValide (Integer[] adresseReseau) {
    return false;
  }

  /**
   * créer une instance de réseau qui servira de salle de tp avec le nom du réseau et le nombre de
   * machines.
   *
   * @param nomReseau le nom du réseau
   * @param nbMachine le nombre de machine compris entre [1-127]
   * @return le réseau créé
   */
  public Reseau createSalleTp(String nomReseau, Integer[] adresseReseau, int nbMachine) {
    if (nbMachine < 1 || nbMachine > 128 || adresseReseau.length != 4) {
      return null;
    }

    Set<Switch> lesSwitchs = new HashSet<Switch>();
    Set<Machine> lesMachines = new HashSet<Machine>();

    Switch monSwitch = new Switch(10, true);
    lesSwitchs.add(monSwitch);

    lesMachines = createMachines(nbMachine, 0, monSwitch);


    Reseau monReseau = new Reseau(nomReseau, creerAdresseReseau(), adressePasserelle, masqueCIDR,
        lesMachines, lesSwitchs);
    this.mesReseaux.add(monReseau);

    return monReseau;
  }

  /**
   * créer une instance de réseau.
   *
   * @param nomReseau le nom du réseau
   * @param nbSwitch le nombre de switch compris entre 1 et 10 ([1-10])
   * @param nbMachine le nombre de machine compris entre 1 et 127 ([1-127])
   * @return le réseau créé
   */
  public Reseau createReseau(String nomReseau, Integer[] adresseReseau, int nbSwitch,
      int nbMachine) {
    if (nbMachine < 1 || nbMachine > 128 || nbSwitch < 1 || nbSwitch > 10) {
      return null;
    }
    if (adresseReseau.length != tailleAdresseIPV4) {
      return null;
    } else {
      for (int i = 0; i < tailleAdresseIPV4; i++) {
        if (adresseReseau[i] < 0 || adresseReseau[i] > 255) {
          return null;
        }
      }
    }

    int adressePremiereMachine = 0;
    Set<Switch> lesSwitchs = new HashSet<Switch>();
    Set<Machine> lesMachines = new HashSet<Machine>();

    for (int i = 0; i < nbSwitch; i++) {
      Switch monSwitch = new Switch(i, false);
      lesSwitchs.add(monSwitch);
      lesMachines.addAll(createMachines(nbMachine / nbSwitch, adressePremiereMachine, monSwitch));
      adressePremiereMachine = nbMachine / nbSwitch;
    }

    Reseau monReseau = new Reseau(nomReseau, creerAdresseReseau(), adressePasserelle, masqueCIDR,
        lesMachines, lesSwitchs);
    this.mesReseaux.add(monReseau);

    return monReseau;
  }

  /**
   * Méthode qui retourne le nombre de machine dans notre réseau.
   *
   * @return le nombre de machine dans notre réseau
   */
  public int combienDeMachines(Reseau monReseau) {
    int nbMachines = 0;
    if (monReseau != null) {
      nbMachines = monReseau.getLesMachines().size();
    }
    return nbMachines;
  }

  /**
   * créer une instance d'UsineReseau si on en a pas déjà une.
   *
   * @return l'instance d'UsineReseau.
   */
  public UsineReseau getUsineReseau() {
    if (monUsine == null) {
      this.monUsine = new UsineReseau();
      return monUsine;
    } else {
      return monUsine;
    }
  }

  /**
   * créer une instance de ReseauUsine.
   */
  private UsineReseau() {
    super();
  }

}
