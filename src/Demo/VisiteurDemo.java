package Demo;

import reseau.Reseau;
import visiteur.AffichageElement;
import visiteur.VisiteurElement;

public class VisiteurDemo {

  public static public void main(String[] args) {
    Reseau monReseau = new Reseau(null, null, null, null, null, null);
    VisiteurElement unVisiteurAffichage = new AffichageElement();
    monReseau.applique(unVisiteurAffichage);
   }
  
}
