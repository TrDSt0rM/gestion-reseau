package reseau;

import visiteur.Element;
import visiteur.VisiteurElement;

/**
 * Classe Machine qui représente une machine informatique avec ses attributs.
 *
 * @author alex.plociennik
 */
public class Machine implements Element {

  /**
   * le numéro IP de la machine sur le réseau (seulement le dernier octet).
   */
  private Integer numeroIp;

  /**
   * le nom de la machine, soit un nom donné soit machine + son numéro IP.
   */
  private String nom;

  /**
   * le switch sur lequel la machine est connectée.
   */
  private Switch leSwitch;

  public Integer getNumeroIp() {
    return numeroIp;
  }

  public String getNom() {
    return nom;
  }

  public Switch getLeSwitch() {
    return leSwitch;
  }

  /**
   * Créer une machine avec tous ses attributs.
   *
   * @param numeroIp le numéro de l'adresse Ip de la machine (128-255)
   * @param nom le nom de la machine
   * @param monSwitch le switch sur lequel la machine est connéctée
   */
  public Machine(Integer numeroIp, String nom, Switch monSwitch) {
    super();
    this.numeroIp = numeroIp;
    this.nom = nom;
    this.leSwitch = monSwitch;
  }

  /**
   * Créer une machine avec seulement son numéro IP et son switch, son nom sera machine + le numero
   * IP.
   *
   * @param numeroIp le numero de l'adresse IP
   */
  public Machine(Integer numeroIp, Switch monSwitch) {
    super();
    new Machine(numeroIp, "Machine" + numeroIp, monSwitch);
  }

  @Override
  public void applique(VisiteurElement unVisiteur) {
    System.out.print("Machine " + this.getNom() + " : " + this.getNumeroIp());
  }
  
}
