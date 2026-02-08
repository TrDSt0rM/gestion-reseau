package verification;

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
  private ErreurReseau adresseReseauValide(Integer[] adresseReseau, List<Reseau> mesReseaux) {
    List<Reseau> lesReseaux = mesReseaux;
    if (adresseReseau.length != tailleAdresseIPV4) {
      return ErreurReseau.ADRESSE_TAILLE_INVALIDE;
    } else {
      for (int i = 0; i < tailleAdresseIPV4; i++) {
        if (adresseReseau[i] < 0 || adresseReseau[i] > 255) {
          return ErreurReseau.OCTET_HORS_LIMITE;
        }
      }
      for (Reseau r : lesReseaux) {
        Integer[] adresseOctet = r.getAdresseOctet();
        if (adresseOctet[0] == adresseReseau[0] || adresseOctet[1] == adresseReseau[1]
            || adresseOctet[2] == adresseReseau[2]) {
          return ErreurReseau.ADRESSE_DEJA_UTILISEE;
        }
      }
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si le masque est valide (i.e. qu'il est soit égal à 16, 24 ou 25)
   *
   * @param masque le masque à vérifier
   * @return <code>true</code> si le masque est valide, <code>false</code> sinon
   */
  public static ErreurReseau verifierMasque(int masque) {
    if (masque != 16 && masque != 24 && masque != 25) {
      return ErreurReseau.MASQUE_INVALIDE;
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si un réseau est correcte.
   *
   * @param monReseau le réseau à vérifier
   * @return <code>true</code> si le réseau est valide, <code>false</code> sinon
   */
  public static ErreurReseau verificationReseau(Reseau monReseau) {
    ErreurReseau reponse = verifierMasque(monReseau.getMasqueSousReseau());
    if (! reponse.equals(ErreurReseau.AUCUNE_ERREUR)) { // il y a eu une erreur
      return reponse;
    }
    if (monReseau.getLesSwitchs().size() == 0) {
      return ErreurReseau.AUCUN_SWITCH;
    }
    if (monReseau.getLesMachines().size() == 0) {
      return ErreurReseau.AUCUNE_MACHINE;
    }
    if (monReseau.getAdresseOctet().length != tailleAdresseIPV4) {
      return ErreurReseau.ADRESSE_TAILLE_INVALIDE;
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si une collection de réseau est correcte.
   *
   * @param mesReseaux les réseaux à vérifier
   * @return <code>true</code> si les réseaux sont valides, <code>false</code> sinon
   */
  public static ErreurReseau verificationReseau(List<Reseau> mesReseaux) {
    // vérifie que chaque réseau est valide
    for (Reseau reseau : mesReseaux) {
      ErreurReseau reponse = verificationReseau(reseau);
      if (! reponse.equals(ErreurReseau.AUCUNE_ERREUR)) { // S'il y a une erreur
        return reponse;
      }
    }
    // vérifie que les adresses réseaux de chaque réseau sont uniques.
    for (int i = 0; i < mesReseaux.size() - 1; i++) {
      Integer[] adresse1 = mesReseaux.get(i).getAdresseOctet();
      for (int j = i + 1; j < mesReseaux.size(); j++) {
        Integer[] adresse2 = mesReseaux.get(j).getAdresseOctet();
        if (adresse1[0] == adresse2[0] && adresse1[1] == adresse2[1] && adresse1[2] == adresse2[2]
            && adresse1[3] == adresse2[3]) {
          return ErreurReseau.ADRESSES_RESEAU_DUPLIQUEES;
        }
      }
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

}
