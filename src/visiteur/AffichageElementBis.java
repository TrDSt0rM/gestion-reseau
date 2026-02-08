package visiteur;

import reseau.Machine;
import reseau.Reseau;
import reseau.Switch;

/**
 * Visiteur concret permettant d'afficher les informations des éléments d'un réseau.
 *
 * <p>Cette classe implémente le pattern Visiteur pour parcourir et afficher
 * les différents composants d'un réseau (Switch, Machine, Reseau).
 * Elle affiche les informations pertinentes de chaque élément visité.
 * </p>
 *
 * @author alex.plociennik
 * @version 1.0
 * @see VisiteurElement
 * @see Switch
 * @see Machine
 * @see Reseau
 */
public class AffichageElementBis implements VisiteurElement {

  @Override
  public void agitSur(Switch unSwitch) {
    System.out.println("nom: " + unSwitch.getNumeroIp());
  }

  @Override
  public void agitSur(Machine uneMachine) {
    System.out.println("nom: " + uneMachine.getNom());
  }

  @Override
  public void agitSur(Reseau unReseau) {
    System.out.println("\nLe Reseau " + unReseau.getNom() + " : ");
    for (Switch leSwitch : unReseau.getLesSwitchs()) {
      leSwitch.applique(this);
      for (Machine uneMachine : leSwitch.getLesMachines()) {
        uneMachine.applique(this);
        System.out.println(); // Sert juste à aller à la ligne
      }
    }
    System.out.println("fin");
  }

  /**
   * Construit une nouvelle instance de AffichageElementBis.
   *
   * <p>Crée un visiteur prêt à afficher les informations des éléments
   * d'un réseau.
   * </p>
   */
  public AffichageElementBis() {
    super();
  }
  
}
