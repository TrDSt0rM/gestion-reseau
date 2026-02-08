package constructeur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import metier.Machine;
import metier.Reseau;
import metier.Switch;

/**
 * Classe Factory pour la classe Reseau.
 *
 * @author alex.plociennik
 * @see metier
 */
public class UsineReseau {

  /**
   * variable globale de l'octet de l'adresse passerelle en base 10.
   */
  private final Integer adressePasserelle = 1;

  /**
   * Variable global pour la valeur du masque à la création de l'usine.
   */
  private final int masqueInitiale = 24;

  /**
   * Variable global pour l'octet de l'adresse IP du premier appareil du réseau en base 10.
   */
  private final int ipPremierAppareilInitiale = 5;

  /**
   * Le masque utilisé lors de la création d'un réseau, il est modifiable.
   */
  private int monMasque;

  /**
   * L'adresse IP du premier appareil du réseau, il est modifiable.
   */
  private int monIpPremierAppareil;

  public int getMonMasque() {
    return monMasque;
  }

  public void setMonMasque(int monMasque) {
    this.monMasque = monMasque;
  }

  public int getIpPremierAppareil() {
    return monIpPremierAppareil;
  }

  public void setIpPremierAppareil(int ipPremierAppareil) {
    this.monIpPremierAppareil = ipPremierAppareil;
  }

  /**
   * créer une instance de réseau qui servira de salle de tp avec le nom du réseau, l'adresse IP du
   * réseau et le nombre de machines.
   *
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IPV4 du réseau
   * @param nbMachine le nombre de machine
   * @return le réseau créé
   */
  public Reseau createSalleTp(String nomReseau, Integer[] adresseReseau, int nbMachine) {

    List<Switch> lesSwitchs = new ArrayList<Switch>();
    Set<Machine> lesMachines = new HashSet<Machine>();

    Switch monSwitch = new Switch(this.monIpPremierAppareil, true);
    lesMachines = createMachines(nbMachine, this.monIpPremierAppareil++, monSwitch);
    monSwitch.setLesMachines(lesMachines);
    lesSwitchs.add(monSwitch);

    Reseau monReseau =
        new Reseau(nomReseau, adresseReseau, adressePasserelle, monMasque, lesMachines, lesSwitchs);

    return monReseau;
  }

  /**
   * créer une instance de réseau avec son nom, son adresse IP, le nombre de switch et le nombre de
   * machines.
   *
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IPV4 du réseau
   * @param nbSwitch le nombre de switch
   * @param nbMachine le nombre de machine
   * @return le réseau créé
   */
  public Reseau createReseau(String nomReseau, Integer[] adresseReseau, int nbSwitch,
      int nbMachine) {

    // List de switch pour ajouter autant de machine par switch
    List<Switch> lesSwitchs = new ArrayList<Switch>();
    // Set de machine pour éviter de créer plusieurs fois la même machine
    Set<Machine> lesMachines = new HashSet<Machine>();

    // int indiquant l'adresse IP du dernier switch
    int dernierIpSwitch = nbSwitch + monIpPremierAppareil;
    for (int i = monIpPremierAppareil; i < dernierIpSwitch; i++) {
      lesSwitchs.add(new Switch(i, false));
    }

    // créer toutes les machines en ajoutant, de manière equitable, autant de machine à chaque
    // switch.
    for (int i = 0; i < nbMachine; i++) {
      Switch leSwitch = lesSwitchs.get(i % lesSwitchs.size());
      Machine uneMachine = new Machine(i + dernierIpSwitch, leSwitch);
      lesMachines.add(uneMachine);
      leSwitch.ajouterMachine(uneMachine);
    }

    Reseau monReseau =
        new Reseau(nomReseau, adresseReseau, adressePasserelle, monMasque, lesMachines, lesSwitchs);

    return monReseau;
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
      Machine maMachine = new Machine(ipPremiereMachine + i, leSwitch);
      lesMachines.add(maMachine);
    }
    return lesMachines;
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
    this.monMasque = masqueInitiale;
    this.monIpPremierAppareil = ipPremierAppareilInitiale;
  }

}
