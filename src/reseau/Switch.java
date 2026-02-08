package reseau;

/**
 * Classe des switchs du réseau.
 *
 * @author alex.plociennik
 */
public class Switch {

  /**
   * le numéro du dernier octet du switch (compris entre 10 et 127).
   */
  private Integer numeroIp;
  
  /**
   * booleen qui nous permet de savoir si le switch est managé par le réseau (0 s'il ne l'est pas).
   */
  private boolean estManage;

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
  }
  
}