package reseau;

import java.util.Set;

/**
 * Classe réseau qui représente un réseau et tous les appareils connectés dessus.
 *
 * @author alex.plociennik
 */
public class Reseau {

  /**
   * le nom du réseau.
   */
  private String nom;

  /**
   * chaine de caractère qui représente l'adresse du réseau (255.255.255.1).
   */
  private String adresse;

  /**
   * tableau contenant l'adresse IP du réseau.
   */
  private Integer[] adresseOctet;

  /**
   * l'octet qui reprénsente le numéro IP de la passerelle de notre réseau (dans notre cas 1).
   */
  private Integer passerelle;

  /**
   * masque de sous reseau dans la notation CIDR (dans notre cas 24).
   */
  private Integer masqueSousReseau;

  /**
   * ensemble des machines sur le réseau.
   */
  private Set<Machine> lesMachines;

  /**
   * ensemble des switchs sur le réseau.
   */
  private Set<Switch> lesSwitchs;

  public String getNom() {
    return nom;
  }

  public void setNom(String nom) {
    this.nom = nom;
  }

  public String getAdresse() {
    return adresse;
  }

  public void setAdresse(String adresse) {
    this.adresse = adresse;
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

  public Set<Switch> getLesSwitchs() {
    return lesSwitchs;
  }

  /**
   * retourne notre adresse IP de réseau en chaîne de caractères.
   *
   * @return l'adresse IP en chaîne de caractères
   */
  private String addressToString() {
    String monAdresse = "";
    for (int i = 0; i < adresseOctet.length; i++) {
      monAdresse = adresseOctet[i].toString() + ".";
    }
    monAdresse.substring(0, monAdresse.length() - 1);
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
      Set<Machine> lesMachines, Set<Switch> lesSwitchs) {
    super();
    this.nom = nom;
    this.adresseOctet = adresse;
    this.adresse = addressToString();
    this.passerelle = passerelle;
    this.masqueSousReseau = masqueSousReseau;
    this.lesMachines = lesMachines;
    this.lesSwitchs = lesSwitchs;
  }

}
