package metier;

import java.util.HashSet;
import java.util.Set;
import visiteur.Element;
import visiteur.VisiteurElement;

/**
 * Classe des switchs du réseau.
 *
 * @author alex.plociennik
 */
public class Switch implements Element {

  /**
   * le numéro du dernier octet du switch (compris entre 10 et 127).
   */
  private Integer numeroIp;

  /**
   * booleen qui nous permet de savoir si le switch est managé par le réseau (0 s'il ne l'est pas).
   */
  private boolean estManage;

  /**
   * l'ensemble des machines connectées au switch.
   */
  private Set<Machine> lesMachines;

  public Integer getNumeroIp() {
    return numeroIp;
  }

  public void setNumeroIp(Integer numeroIp) {
    this.numeroIp = numeroIp;
  }

  public Boolean getEstManage() {
    return estManage;
  }

  public void setEstManage(Boolean estManage) {
    this.estManage = estManage;
  }

  public Set<Machine> getLesMachines() {
    return lesMachines;
  }

  public void setLesMachines(Set<Machine> lesMachines) {
    this.lesMachines = lesMachines;
  }

  /**
   * Ajout une machine au set de machines que possède le switch.
   *
   * @param machine la nouvelle machine à ajouter
   * @return <code>true</code> si la machine a bien été ajoutée au set, <code>false</code> sinon
   */
  public boolean ajouterMachine(Machine machine) {
    return lesMachines.add(machine);
  }

  /**
   * Créer une instance de switch avec tous ses attributs.
   *
   * @param numeroIp le numéro du switch sur le réseau
   * @param estManage si le switch est managé par le réseau (s'il est connecté)
   */
  public Switch(Integer numeroIp, Boolean estManage) {
    super();
    this.numeroIp = numeroIp;
    this.estManage = estManage;
    this.lesMachines = new HashSet<Machine>();
  }

  @Override
  public String applique(VisiteurElement unVisiteur) {
    return unVisiteur.agitSur(this);
  }

}
