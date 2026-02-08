package visiteur;

import metier.Machine;
import metier.Reseau;
import metier.Switch;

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
    for (Switch leSwitch : unReseau.getLesSwitchs()) {
      chaineRetour += "  "; // pour faire une indentation de 2 lors de l'affichage 
      chaineRetour += leSwitch.applique(this) + " : \n";
      for (Machine uneMachine : leSwitch.getLesMachines()) {
        chaineRetour += "    "; // pour faire une indentation de 4 lors de l'affichage 
        chaineRetour += uneMachine.applique(this) + "\n";
      }
    }
    return chaineRetour;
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
