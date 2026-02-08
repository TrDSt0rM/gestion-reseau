package visiteur;

import reseau.Machine;
import reseau.Reseau;
import reseau.Switch;

/**
 * Interface représentant un visiteur dans le pattern Visiteur.
 *
 * <p>Cette interface définit les opérations qui peuvent être effectuées sur
 * différents types d'éléments concrets. Chaque méthode {@code agitSur}
 * correspond à un type spécifique d'élément visitable.
 * </p>
 *
 * <p>Le pattern Visiteur permet d'ajouter de nouvelles opérations aux éléments
 * sans modifier leur structure, en séparant l'algorithme de la structure
 * sur laquelle il opère.
 * </p>
 *
 * @author alex.plociennik
 * @version 1.0
 * @see Element
 * @see Switch
 * @see Machine
 * @see Reseau
 */
public interface VisiteurElement {
  
  /**
   * Effectue une opération spécifique sur un objet de type Switch.
   *
   * @param unSwitch le switch à visiter
   * @throws NullPointerException si unComposant1 est null
   */
  public void agitSur(Switch unSwitch);
  
  /**
   * Effectue une opération spécifique sur un objet de type Machine.
   *
   * @param uneMachine la machine à visiter
   * @throws NullPointerException si unComposant2 est null
   */
  public void agitSur(Machine uneMachine);
  
  /**
   * Effectue une opération spécifique sur un objet de type Reseau.
   *
   * @param unReseau le reseau à visiter
   * @throws NullPointerException si unContainer est null
   */
  public void agitSur(Reseau unReseau);
  
}