package facade;

import java.util.ArrayList;
import java.util.List;
import mediateur.MediateurSysteme;
import reseau.Reseau;
import reseau.UsineReseau;

/**
 * Façade des classes de la gestion du réseau.
 *
 * @author alex.plociennik
 */
public class Systeme {

  public static Systeme monSysteme;

  /**
   * Ensemble de tous les réseaux créés.
   */
  private List<Reseau> mesReseaux;

  /**
   * Renvoie une copie du set des réseaux.
   *
   * @return une copie du set des réseaux
   */
  public List<Reseau> getMesReseaux() {
    List<Reseau> mesReseauxCopies = new ArrayList<Reseau>();
    mesReseauxCopies.addAll(mesReseaux);
    return mesReseauxCopies;
  }

  /**
   * Constructeur de la classe.
   */
  private Systeme() {
    super();
  }

  /**
   * Singleton de la classe Systeme.
   *
   * @return l'instance de systeme si elle est déjà créer ou sinon la créer et la renvoie.
   */
  public static Systeme getSysteme() {
    if (monSysteme == null) {
      monSysteme = new Systeme();
    }
    return monSysteme;
  }

  /**
   * ajouter un réseau avec tous ses attributs.
   *
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IP V4 du réseau
   * @param nbSwitch le nombre de switch dans le réseau
   * @param masque les masque de sous-réseau dans le format CIDR
   * @param nbMachine le nombre de machine dans le réseau
   * @return <code>true</code> si le réseau a été créé, <code>false</code> sinon
   */
  public boolean ajouterReseau(String nomReseau, Integer[] adresseReseau, int masque, int nbSwitch,
      int nbMachine) {
    return mesReseaux.add(UsineReseau.createReseau(nomReseau, adresseReseau,
        masque, nbSwitch, nbMachine));
  }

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

  /**
   * supprime un réseau à partir de son nom.
   *
   * @param nom le nom du réseau à supprimer
   * @return <code>true</code> si le réseau a été supprimé, <code>false</code> sinon
   */
  public boolean retirerReseau(String nom) {
    return mesReseaux.removeIf(r -> r.getNom().equals(nom));
  }

}
