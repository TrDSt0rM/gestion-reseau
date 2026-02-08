package facade;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import observer.Observer;
import reseau.Reseau;
import reseau.UsineListeReseau;
import reseau.UsineReseau;
import verification.ErreurReseau;
import verification.VerifierReseau;
import visiteur.AffichageElement;
import visiteur.AffichageElementBis;
import visiteur.VisiteurElement;

/**
 * Façade des classes de la gestion du réseau.
 *
 * @author alex.plociennik
 */
public class Systeme implements Subject {

  public static Systeme monSysteme;

  /**
   * Ensemble de tous les réseaux créés.
   */
  private List<Reseau> mesReseaux;

  /**
   * Instance d'UsineReseau pour utiliser les méthodes de la classe.
   */
  private UsineReseau usineReseau;

  /**
   * Instance d'UsineListeReseau pour utiliser les méthodes de la classe.
   */
  private UsineListeReseau usineListeReseau;
  
  /**
   * Le réseau selectionné et/ou en cours de modification.
   */
  private Reseau currentReseau;
  
  
  /**
   * Liste contenant toutes les vues rattachées à la façade.
   */
  private Set<Observer> mesVues;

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
  public Systeme() {
    this.mesReseaux = new ArrayList<>(); // Initialiser la liste
    this.usineReseau = new UsineReseau(); // Initialiser l'usine
    this.usineListeReseau = new UsineListeReseau(usineReseau);
    this.mesVues = new HashSet<Observer>(); // Initialisation de la liste des vues
    this.currentReseau = null;
  }

  /**
   * Afficher tous les réseaux avec la première méthode d'affichage.
   */
  public void afficherReseau() {
    VisiteurElement unVisiteurAffichage = new AffichageElement();
    for (Reseau reseau : mesReseaux) {
      reseau.applique(unVisiteurAffichage);
    }
  }
  
  /**
   * Afficher tous les réseaux avec la deuxième méthode d'affichage.
   */
  public void afficherReseauBis() {
    VisiteurElement unVisiteurAffichage = new AffichageElementBis();
    for (Reseau reseau : mesReseaux) {
      reseau.applique(unVisiteurAffichage);
    }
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
  public ErreurReseau ajouterReseau(String nomReseau, Integer[] adresseReseau, int masque, int nbSwitch,
      int nbMachine) {
    Reseau monReseau =
        usineReseau.createReseau(nomReseau, adresseReseau, masque, nbSwitch, nbMachine);
    ErreurReseau reponse = VerifierReseau.verificationReseau(monReseau);
    if (reponse.equals(ErreurReseau.AUCUNE_ERREUR)) {
      this.currentReseau = monReseau;
      mesReseaux.add(monReseau);
      return reponse;
    }
    return reponse;
  }

  /**
   * ajoute une liste de réseau à partir d'un fichier JSON.
   *
   * @param nomFichier le nom du fichier JSON
   * @return <code>true</code> si les réseaux ont été créé, <code>false</code> sinon
   */
  public ErreurReseau ajouterListeReseau(File nomFichier) {
    try {
      List<Reseau> reseauxCrees = usineListeReseau.createListeReseau(nomFichier);
      
      // ajoute les réseaux pour la vérification
      List<Reseau> reseauVerifier = new ArrayList<Reseau>();
      reseauVerifier.addAll(reseauxCrees);
      reseauVerifier.addAll(mesReseaux);
      
      ErreurReseau reponse = VerifierReseau.verificationReseau(reseauVerifier); 
      if (reponse.equals(ErreurReseau.AUCUNE_ERREUR)) {
        this.currentReseau = reseauxCrees.get(0);
        mesReseaux.addAll(reseauxCrees);
        return reponse;
      }
      return reponse;
    } catch (FileNotFoundException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
      return ErreurReseau.FICHIER_INDISPONIBLE;
    }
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

  @Override
  public void attach(Observer observer) {
    mesVues.add(observer);
  }

  @Override
  public void detach(Observer observer) {
    mesVues.remove(observer);
  }

  @Override
  public void Notify() {
    for (Observer vue : mesVues) {
      vue.update();
    }
  }

}
