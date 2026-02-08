package mediateur;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import reseau.Reseau;
import reseau.UsineReseau;
import verification.ErreurReseau;
import verification.VerifierReseau;

/**
 * Classe qui permet de gérer les actions entre la façade, l'usine et les vérifications.
 *
 * @author alex.plociennik
 */
public class MediateurSysteme {
  
  UsineReseau monUsineReseau = new UsineReseau();

  /**
   * ajouter un réseau avec tous ses attributs.
   *
   * @param lesReseaux les réseaux déjà créés
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IP V4 du réseau
   * @param nbSwitch le nombre de switch dans le réseau
   * @param nbMachine le nombre de machine dans le réseau
   * @return <code>true</code> si le réseau a été créé, <code>false</code> sinon
   */
  public Reseau createReseau(List<Reseau> lesReseaux, String nomReseau,
      Integer[] adresseReseau, int masque, int nbSwitch, int nbMachine) {
    Reseau monReseau =
        this.monUsineReseau.createReseau(nomReseau, adresseReseau, masque, nbSwitch, nbMachine);
    if (!VerifierReseau.verificationReseau(monReseau)) {
      return null;
    }
    return monReseau;
  }

  /**
   * Modifie l'adresse d'un reseau si la nouvelle adresse est valide et que l'ancienne adresse
   * existe.
   *
   * @param ancienneAdresse l'ancienne adresse du réseau à modifier
   * @param nouvelleAdresse la nouvelle adresse réseau à modifier
   * @return <code>true</code> si l'adresse du réseau a été modifiée, <code>false</code> sinon
   */
  public boolean modifierAdresseReseau(List<Reseau> mesReseaux, Integer[] ancienneAdresse,
      Integer[] nouvelleAdresse) {
    if (!VerifierReseau.adresseReseauValide(nouvelleAdresse)) {
      return false;
    }
    for (Reseau reseau : mesReseaux) {
      if (reseau.getAdresseOctet().equals(ancienneAdresse)) {
        reseau.setAdresseOctet(nouvelleAdresse);
        return true;
      }
    }
    return false;
  }
}

// code temporaire provenant de façade
/**
 * modifie l'adresse d'un réseau.
 *
 * @param ancienneAdresse l'ancienne adresse du réseau
 * @param nouvelleAdresse la nouvelle adresse du réseau
 * @return <code>true</code> si l'adresse du réseau a été modifiée, <code>false</code> sinon
 */
public boolean modifierAdresseReseau(Integer[] ancienneAdresse, Integer[] nouvelleAdresse) {
  return MediateurSysteme.modifierAdresseReseau(mesReseaux, ancienneAdresse, nouvelleAdresse);
}

ErreurReseau reponse;
reseau = monUsineReseau.createReseau("SalleTP1", adresse, 24, 2, 5);
assertTrue(reseau != null);

reponse = VerifierReseau.verifierMasque(reseau.getMasqueSousReseau());
assertFalse(reponse.estErreur());

reseau.setMasqueSousReseau(null);
