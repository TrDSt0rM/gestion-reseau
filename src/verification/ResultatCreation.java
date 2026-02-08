package verification;

import java.util.ArrayList;
import java.util.List;
import metier.Reseau;

/**
 * Classe encapsulant le résultat de la création d'une liste de réseaux. Contient les réseaux créés
 * avec succès et les erreurs rencontrées.
 * 
 * @author alex.plociennik
 */
public class ResultatCreation {
  private List<Reseau> reseaux;
  private List<List<ErreurReseau>> erreurs;
  private List<String> nomsReseauxEnErreur;

  /**
   * Constructeur de la classe ResultatCreation.
   */
  public ResultatCreation() {
    this.reseaux = new ArrayList<>();
    this.erreurs = new ArrayList<List<ErreurReseau>>();
    this.nomsReseauxEnErreur = new ArrayList<>();
  }

  /**
   * Ajoute le réseau créé, peut être null.
   * 
   * @param reseau le réseau à ajouter
   */
  public void ajouterReseau(Reseau reseau) {
    reseaux.add(0, reseau);
  }

  /**
   * Ajoute la liste d'erreur recontrée lors de la lecture du JSON, peut être vide.
   * 
   * @param lesErreurs l'erreur rencontrée
   * @param nomReseau le nom du réseau en erreur (peut être null)
   */
  public void ajouterErreur(List<ErreurReseau> lesErreurs, String nomReseau) {
    erreurs.add(lesErreurs);
    if (nomReseau != null) {
      nomsReseauxEnErreur.add(nomReseau);
    }
  }

  public List<Reseau> getReseaux() {
    return reseaux;
  }

  public List<List<ErreurReseau>> getErreurs() {
    return erreurs;
  }

  public List<String> getNomsReseauxEnErreur() {
    return nomsReseauxEnErreur;
  }
}
