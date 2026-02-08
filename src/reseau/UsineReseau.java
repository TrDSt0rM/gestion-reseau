package reseau;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Classe Factory pour la classe Reseau.
 *
 * @author alex.plociennik
 */
public class UsineReseau {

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

    List<Switch> lesSwitchs = new ArrayList<Switch>();
    Set<Machine> lesMachines = new HashSet<Machine>();

    Switch monSwitch = new Switch(10, true);
    lesMachines = createMachines(nbMachine, 0, monSwitch);
    monSwitch.setLesMachines(lesMachines);
    lesSwitchs.add(monSwitch);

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

    // List de switch pour ajouter autant de machine par switch
    List<Switch> lesSwitchs = new ArrayList<Switch>();
    // Set de machine pour éviter de créer plusieurs fois la même machine
    Set<Machine> lesMachines = new HashSet<Machine>();

    for (int i = 0; i < nbSwitch; i++) {
      lesSwitchs.add(new Switch(i, false));
    }

    // créer toutes les machines en ajoutant, de manière equitable, autant de machine à chaque
    // switch.
    for (int i = 0; i < nbMachine; i++) {
      Switch leSwitch = lesSwitchs.get(i % lesSwitchs.size());
      Machine uneMachine = new Machine(i, leSwitch);
      lesMachines.add(uneMachine);
      leSwitch.ajouterMachine(uneMachine);
    }

    Reseau monReseau =
        new Reseau(nomReseau, adresseReseau, adressePasserelle, masque, lesMachines, lesSwitchs);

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
