package verification;

import facade.Systeme;
import java.util.HashMap;
import java.util.List;
import reseau.Reseau;

/**
 * Classe qui permet les vérifications des erreurs.
 *
 * @author alex.plociennik
 */
public class VerifierReseau {

  /**
   * nombre d'octet que contient une adresse IP V4.
   */
  private static int tailleAdresseIPV4 = 4;

  /**
   * Objet d'instance Systeme pour utiliser les méthodes de la façade.
   */
  private static Systeme monSysteme = Systeme.getSysteme();

  /**
   * HashMap pour la gestion des erreurs.
   */
  private HashMap<String, Integer> lesErreurs = new HashMap<>();

  public HashMap<String, Integer> getLesErreurs() {
    return lesErreurs;
  }

  /**
   * Vérifie la validité d'une adresse (octet compris entre 0 et 255 et si elle est déjà utilisée).
   *
   * @param adresseReseau l'adresse à vérifier
   * @return <code>true</code> si l'adresse est valide et pas encore utilisée, <code>false</code>
   *         sinon
   */
  public static boolean adresseReseauValide(Integer[] adresseReseau) {
    List<Reseau> lesReseaux = monSysteme.getMesReseaux();
    if (adresseReseau.length != tailleAdresseIPV4) {
      return false;
    } else {
      for (int i = 0; i < tailleAdresseIPV4; i++) {
        if (adresseReseau[i] < 0 || adresseReseau[i] > 255) {
          return false;
        }
      }
      for (Reseau r : lesReseaux) {
        Integer[] adresseOctet = r.getAdresseOctet();
        if (adresseOctet[0] == adresseReseau[0] || adresseOctet[1] == adresseReseau[1]
            || adresseOctet[2] == adresseReseau[2]) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Vérifie si le masque est valide (i.e. qu'il est soit égal à 16, 24 ou 25)
   *
   * @param masque le masque à vérifier
   * @return <code>true</code> si le masque est valide, <code>false</code> sinon
   */
  public static boolean verifierMasque(int masque) {
    if (masque != 16 && masque != 24 && masque != 25) {
      return false;
    }
    return true;
  }

  /**
   * Vérifie si un réseau est correcte.
   *
   * @param monReseau le réseau à vérifier
   * @return <code>true</code> si le réseau est valide, <code>false</code> sinon
   */
  public static boolean verificationReseau(Reseau monReseau) {
    if (!verifierMasque(monReseau.getMasqueSousReseau())) {
      return false;
    }
    if (monReseau.getAdresseOctet().length != tailleAdresseIPV4) {
      return false;
    }
    return true;
  }

  /**
   * Vérifie si une collection de réseau est correcte.
   *
   * @param mesReseaux les réseaux à vérifier
   * @return <code>true</code> si les réseaux sont valides, <code>false</code> sinon
   */
  public static boolean verificationReseau(List<Reseau> mesReseaux) {
    // vérifie que chaque réseau est valide
    for (Reseau reseau : mesReseaux) {
      if (!verificationReseau(reseau)) {
        return false;
      }
    }
    // vérifie que les adresses réseaux de chaque réseau sont uniques.
    for (int i = 0; i < mesReseaux.size() - 1; i++) {
      Integer[] adresse1 = mesReseaux.get(i).getAdresseOctet();
      for (int j = i + 1; j < mesReseaux.size(); j++) {
        Integer[] adresse2 = mesReseaux.get(j).getAdresseOctet();
        if (adresse1[0] == adresse2[0] && adresse1[1] == adresse2[1] && adresse1[2] == adresse2[2]
            && adresse1[3] == adresse2[3]) {
          return false;
        }
      }
    }
    return true;
  }

}
