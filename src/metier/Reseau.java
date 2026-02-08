package metier;

import java.util.List;
import java.util.Set;
import visiteur.Element;
import visiteur.VisiteurElement;

/**
 * Classe réseau qui représente un réseau et tous les appareils connectés dessus.
 *
 * <p>Un réseau possède différents carctèristique comme un nom, une adresseIP unique, un numéro IP 
 * de passerelle toujours affecté à 1, un masque de sous réseau écrit dans sa notation CIDR, un
 * ensemble de machine avec une capacité maximal en fonction du masque et un ensemble de switch
 * avec, lui aussi, une capacité maximal en fonction du masque.
 * </p>
 *
 * @author alex.plociennik
 */
public class Reseau implements Element {

  /**
   * le nom du réseau.
   */
  private String nom;

  /**
   * tableau contenant l'adresse IP du réseau.
   */
  private Integer[] adresseOctet;

  /**
   * l'octet qui reprénsente le numéro IP de la passerelle de notre réseau (dans notre cas 1).
   */
  private Integer passerelle;

  /**
   * masque de sous reseau dans la notation CIDR (soit 16, 24 ou 25).
   */
  private Integer masqueSousReseau;

  /**
   * ensemble des machines sur le réseau.
   */
  private Set<Machine> lesMachines;

  /**
   * ensemble des switchs sur le réseau.
   */
  private List<Switch> lesSwitchs;

  public String getNom() {
    return nom;
  }

  public void setNom(String nom) {
    this.nom = nom;
  }

  public Integer[] getAdresseOctet() {
    return adresseOctet;
  }

  public void setAdresseOctet(Integer[] adresseOctet) {
    this.adresseOctet = adresseOctet;
  }

  public Integer getPasserelle() {
    return passerelle;
  }

  public void setPasserelle(Integer passerelle) {
    this.passerelle = passerelle;
  }

  public Integer getMasqueSousReseau() {
    return masqueSousReseau;
  }

  public void setMasqueSousReseau(Integer masqueSousReseau) {
    this.masqueSousReseau = masqueSousReseau;
  }

  public Set<Machine> getLesMachines() {
    return lesMachines;
  }

  public List<Switch> getLesSwitchs() {
    return lesSwitchs;
  }

  public String getAdresseText() {
    return addressToString();
  }

  /**
   * retourne notre adresse IP de réseau en chaîne de caractères.
   *
   * @return l'adresse IP en chaîne de caractères
   */
  private String addressToString() {
    String monAdresse = "";
    for (int i = 0; i < adresseOctet.length; i++) {
      monAdresse += adresseOctet[i].toString();
      if (i < adresseOctet.length - 1) { // Ajoute un point sauf pour le dernier
        monAdresse += ".";
      }
    }
    return monAdresse;
  }

  /**
   * Créer une instance de réseau avec tous ses attributs.
   *
   * @param nom le nom du réseau
   * @param adresse l'adresse du réseau (255.255.255.1)
   * @param passerelle l'octet de la passerelle (dans notre cas 1)
   * @param masqueSousReseau nombre de masque selon la notation CIDR
   * @param lesMachines l'ensemble des machines que contient le réseau
   * @param lesSwitchs l'ensemble des switchs que contient le réseau
   */
  public Reseau(String nom, Integer[] adresse, Integer passerelle, Integer masqueSousReseau,
      Set<Machine> lesMachines, List<Switch> lesSwitchs) {
    super();
    this.nom = nom;
    this.adresseOctet = adresse;
    this.passerelle = passerelle;
    this.masqueSousReseau = masqueSousReseau;
    this.lesMachines = lesMachines;
    this.lesSwitchs = lesSwitchs;
  }

  @Override
  public String applique(VisiteurElement unVisiteur) {
    return unVisiteur.agitSur(this);
  }

}
