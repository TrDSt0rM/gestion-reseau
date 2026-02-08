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
   * variable globale du masque de sous réseau selon la notation CIDR.
   */
  private static Integer masqueCIDR = 24;

  /**
   * variable globale de l'octet de l'adresse passerelle en base 10.
   */
  private static Integer adressePasserelle = 1;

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
   * créer une instance de réseau qui servira de salle de tp avec le nom du réseau et le nombre de
   * machines.
   *
   * @param nomReseau le nom du réseau 
   * @param adresseReseau l'adresse IPV4 du réseau  
   * @param masque le masque de sous-réseau dans le format CIDR
   * @param nbMachine le nombre de machine compris entre [1-127]
   * @return le réseau créé
   */
  public Reseau createSalleTp(String nomReseau, Integer[] adresseReseau, int masque,
      int nbMachine) {

    Set<Switch> lesSwitchs = new HashSet<Switch>();
    Set<Machine> lesMachines = new HashSet<Machine>();

    Switch monSwitch = new Switch(10, true);
    lesSwitchs.add(monSwitch);

    lesMachines = createMachines(nbMachine, 0, monSwitch);

    Reseau monReseau =
        new Reseau(nomReseau, adresseReseau, adressePasserelle, masque, lesMachines, lesSwitchs);

    return monReseau;
  }

  /**
   * créer une instance de réseau.
   *
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IPV4 du réseau
   * @param masque le masque de sous-réseau dans le format CIDR
   * @param nbSwitch le nombre de switch compris entre 1 et 10 ([1-10])
   * @param nbMachine le nombre de machine compris entre 1 et 127 ([1-127])
   * @return le réseau créé
   */
  public Reseau createReseau(String nomReseau, Integer[] adresseReseau, int masque, int nbSwitch,
      int nbMachine) {

    int adressePremiereMachine = 0;
    Set<Switch> lesSwitchs = new HashSet<Switch>();
    Set<Machine> lesMachines = new HashSet<Machine>();

    for (int i = 0; i < nbSwitch; i++) {
      Switch monSwitch = new Switch(i, false);
      lesSwitchs.add(monSwitch);
      lesMachines.addAll(createMachines(nbMachine / nbSwitch, adressePremiereMachine, monSwitch));
      adressePremiereMachine = nbMachine / nbSwitch;
    }

    Reseau monReseau = new Reseau(nomReseau, adresseReseau, adressePasserelle, masqueCIDR,
        lesMachines, lesSwitchs);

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
   * créer une instance de ReseauUsine.
   */
  public UsineReseau() {
    super();
  }

}
