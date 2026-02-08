package visiteur;

/**
 * Interface représentant un élément visitable dans le pattern Visiteur.
 *
 * <p>Cette interface définit le contrat pour tous les éléments qui peuvent accepter un visiteur et 
 * lui permettre d'effectuer des opérations sur eux.
 * </p>
 *
 * @author alex.plociennik
 * @version 1.0
 * @see VisiteurElement
 */
public interface Element {

  /**
   * Accepte un visiteur et lui permet d'effectuer une opération sur cet élément.
   *
   * @param unVisiteur le visiteur qui va effectuer une opération sur cet élément
   * @throws NullPointerException si unVisiteur est null
   */
  public String applique(VisiteurElement unVisiteur);

}
