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
public class AffichageElement implements VisiteurElement {

  @Override
  public String agitSur(Switch unSwitch) {
    return "Switch " + unSwitch.getNumeroIp();
  }

  @Override
  public String agitSur(Machine uneMachine) {
    return "Machine " + uneMachine.getNom() + " : " + uneMachine.getNumeroIp();
  }

  @Override
  public String agitSur(Reseau unReseau) {
    String chaineRetour = "";
    chaineRetour += "\nLe Reseau " + unReseau.getNom() + " : \n";
    for (Machine uneMachine : unReseau.getLesMachines()) {
      chaineRetour += "  "; // pour faire une indentation lors de l'affichage de 2
      chaineRetour += uneMachine.applique(this) + " connectée au ";
      chaineRetour += uneMachine.getLeSwitch().applique(this) + "\n";
    }
    return chaineRetour;
  }

  /**
   * Construit une nouvelle instance de AffichageElement.
   *
   * <p>Crée un visiteur prêt à afficher les informations des éléments
   * d'un réseau.
   * </p>
   */
  public AffichageElement() {
    super();
  }
  
}
