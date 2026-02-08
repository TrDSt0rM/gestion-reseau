package facade;

import observer.Observer;

/**
 * Interface représentant un élément intéragissant avec des vues dans le pattern Observer.
 *
 * <p>Cette interface définit le contrat pour tous les éléments qui peuvent accepter un observer et 
 * lui permettre d'effectuer des opérations sur eux.
 * </p>
 *
 * @author alex.plociennik
 * @version 1.0
 * @see Systeme
 */
public interface Subject {
  
  /**
   * Rattache un observer à la liste d'observer.
   *
   * @param observer le nouvel observer à ajouter
   */
  public void attach(Observer observer);
  
  /**
   * Retire un observeur de la liste d'observer.
   *
   * @param observer l'observer à supprimer
   */
  public void detach(Observer observer);
  
  /**
   * Met à jour toutes les vues après une modification d'une des vues.
   */
  public void Notify();
  
}
