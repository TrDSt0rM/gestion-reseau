package facade;

import constructeur.UsineListeReseau;
import constructeur.UsineReseau;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import metier.Reseau;
import observer.Observer;
import org.json.JSONException;
import verification.ErreurReseau;
import verification.ResultatCreation;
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

  /**
   * Ensemble de tous les réseaux créés.
   */
  private List<Reseau> mesReseaux;

  /**
   * Instance d'UsineReseau pour utiliser les méthodes de la classe.
   */
  private UsineReseau monUsineReseau;

  /**
   * Instance d'UsineListeReseau pour utiliser les méthodes de la classe.
   */
  private UsineListeReseau monUsineListeReseau;

  /**
   * Instance de VerifierReseau pour utiliser les méthodes de la classe.
   */
  private VerifierReseau monVerificateur;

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

  public Reseau getCurrentReseau() {
    return this.currentReseau;
  }
  
  public void setCurrentReseau(Reseau currentReseau) {
    this.currentReseau = currentReseau;
  }

  /**
   * Constructeur de la classe.
   */
  public Systeme() {
    this.mesReseaux = new ArrayList<>(); // Initialiser la liste
    this.monUsineReseau = new UsineReseau(); // Initialiser l'usine
    this.monUsineListeReseau = new UsineListeReseau(monUsineReseau);
    this.monVerificateur = new VerifierReseau();
    this.mesVues = new HashSet<Observer>(); // Initialisation de la liste des vues
    this.currentReseau = null;
  }

  /**
   * Afficher tous les réseaux avec la première méthode d'affichage.
   *
   * @return la chaine de caractère qui contient l'affichage
   */
  public String afficherReseau() {
    String retour = "";
    VisiteurElement unVisiteurAffichage = new AffichageElement();
    for (Reseau reseau : mesReseaux) {
      retour += reseau.applique(unVisiteurAffichage);
      retour += "\n";
    }
    return retour;
  }

  /**
   * Afficher tous les réseaux avec la deuxième méthode d'affichage.
   *
   * @return la chaine de caractère qui contient l'affichage
   */
  public String afficherReseauBis() {
    String retour = "";
    VisiteurElement unVisiteurAffichage = new AffichageElementBis();
    for (Reseau reseau : mesReseaux) {
      retour += reseau.applique(unVisiteurAffichage);
      retour += "\n";
    }
    return retour;
  }

  /**
   * ajouter un réseau avec tous ses attributs.
   * 
   * <p>Ajoute un réseau avec tous ses attributs si et seulement si le réseau est valide. La méthode
   * renvoie une liste qui contient toutes les erreurs qui ont été soulevé lors de la vérification
   * ou sinon elle contient juste AUCUNE_ERRREUR.
   * </p>
   *
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IP V4 du réseau
   * @param nbMachine le nombre de machine dans le réseau
   * @return <code>true</code> si le réseau a été créé, <code>false</code> sinon
   */
  public List<ErreurReseau> ajouterReseauSalleTp(String nomReseau, Integer[] adresseReseau,
      int nbMachine) {
    Reseau monReseau = monUsineReseau.createSalleTp(nomReseau, adresseReseau, nbMachine);
    List<ErreurReseau> reponse = new ArrayList<ErreurReseau>();
    reponse = monVerificateur.verificationReseau(monReseau);
    if (reponse.contains(ErreurReseau.AUCUNE_ERREUR)) {
      this.currentReseau = monReseau;
      mesReseaux.add(monReseau);
      return reponse;
    }
    return reponse;
  }

  /**
   * ajouter un réseau avec tous ses attributs.
   * 
   * <p>Ajoute un réseau avec tous ses attributs si et seulement si le réseau est valide. La méthode
   * renvoie une liste qui contient toutes les erreurs qui ont été soulevé lors de la vérification
   * ou sinon elle contient juste AUCUNE_ERRREUR.
   * </p>
   *
   * @param nomReseau le nom du réseau
   * @param adresseReseau l'adresse IP V4 du réseau
   * @param nbSwitch le nombre de switch dans le réseau
   * @param nbMachine le nombre de machine dans le réseau
   * @return <code>true</code> si le réseau a été créé, <code>false</code> sinon
   */
  public List<ErreurReseau> ajouterReseau(String nomReseau, Integer[] adresseReseau, int nbSwitch,
      int nbMachine) {
    Reseau monReseau = monUsineReseau.createReseau(nomReseau, adresseReseau, nbSwitch, nbMachine);
    List<ErreurReseau> reponse = new ArrayList<ErreurReseau>();
    reponse = monVerificateur.verificationReseau(monReseau);
    if (reponse.contains(ErreurReseau.AUCUNE_ERREUR)) {
      this.currentReseau = monReseau;
      mesReseaux.add(monReseau);
      return reponse;
    }
    return reponse;
  }

  /**
   * ajoute une liste de réseau à partir d'un fichier JSON.
   *
   * <p>La méthode lit un fichier JSON et crée un réseau s'il ne manque aucune clé et si le fichier 
   * est syntaxiquement correcte. Elle vérifie ensuite si les réseaux créés sont valides (i.e. si le
   * masque est bien un masque autorisé, si l'adresse IP est de bonne taille, que ses valeurs sont
   * bien des octets écrit en base 10 et si elle n'est pas déjà utilisée, ect). Puis elle ajoute les
   * réseaux valides à la liste des réseaux et finit par construire la liste de liste d'erreur de
   * retour qui contient pour chaque réseau du JSON une liste qui indique quelles erreurs ont été
   * soulevé ou sinon la liste contiendra AUCUNE_ERREUR.
   * </p>
   *
   * @param nomFichier le nom du fichier JSON
   * @return retourne soit une erreur si le fichier est indisponible, soit une erreur s'il y a une
   *         erreur de syntaxe dans le JSON ou soit la liste qui contient pour chaque réseau dans le
   *         JSON sa liste d'erreur (ou au moins AUCUNE_ERREUR).
   */
  public List<List<ErreurReseau>> ajouterListeReseau(File nomFichier) {
    // liste de liste d'erreur qui sera retournée
    List<List<ErreurReseau>> maListeReponse = new ArrayList<List<ErreurReseau>>();

    try {
      ResultatCreation resultat = monUsineListeReseau.createListeReseau(nomFichier);

      // La liste des réseaux créés non vérifier
      List<Reseau> reseauNonVerifie = new ArrayList<Reseau>();
      List<Reseau> tousLesReseauxDuFichier = resultat.getReseaux();

      // ajoute tous les réseaux non null à la liste de des réseaux à vérifier
      for (Reseau unReseau : tousLesReseauxDuFichier) {
        if (unReseau != null) {
          reseauNonVerifie.add(unReseau);
        }
      }

      // Liste de liste d'erreur obtenue après la vérification des réseaux
      List<List<ErreurReseau>> maListeDesErreursReseaux =
          monVerificateur.verificationReseau(reseauNonVerifie, mesReseaux);
      // pour chaque liste d'erreur si elle ne contient aucune erreur alors on ajoute le réseau
      for (int i = 0; i < maListeDesErreursReseaux.size(); i++) {
        List<ErreurReseau> uneListe = maListeDesErreursReseaux.get(i);
        if (uneListe.contains(ErreurReseau.AUCUNE_ERREUR)) {
          mesReseaux.add(reseauNonVerifie.get(i));
        }
      }

      // construction de la liste retour avec les erreurs obtenues lors de la lecture du JSON et
      // lors de la vérification des Reseau.

      int j = 0; // itérateur pour parcours la liste de liste d'erreur des réseaux vérifiés
      for (int i = 0; i < resultat.getErreurs().size(); i++) {
        if (tousLesReseauxDuFichier.get(i) == null) {
          maListeReponse.add(resultat.getErreurs().get(i));
        } else {
          maListeReponse.add(maListeDesErreursReseaux.get(j++));
        }
      }
      return maListeReponse;

    } catch (FileNotFoundException e) {
      // Erreur fichier indisponible => on arrête tout
      e.printStackTrace();
      List<ErreurReseau> erreurFichier = List.of(ErreurReseau.FICHIER_INDISPONIBLE);
      maListeReponse.add(erreurFichier);
      return maListeReponse;
    } catch (JSONException e) {
      // Erreur de syntaxe JSON => on arrête tout
      e.printStackTrace();
      List<ErreurReseau> erreurFichier = List.of(ErreurReseau.SYNTAXE_JSON_INVALIDE);
      maListeReponse.add(erreurFichier);
      return maListeReponse;
    }
  }

  /**
   * modifie la valeur des masques de sous-réseau que va créer l'usine de réseau.
   *
   * @param nouveauMasque la nouvelle valeur du masque
   * @return renvoie <code>true</code> si la valeur a bien été modifiée, <code>false</code> sinon
   */
  public boolean modifierMasqueUsineReseau(int nouveauMasque) {
    monUsineReseau.setMonMasque(nouveauMasque);
    return monUsineReseau.getMonMasque() == nouveauMasque ? true : false;
  }

  /**
   * modifie la valeur des masques de sous-réseau que va créer l'usine de réseau.
   *
   * @param nouvelleAdresseIp la nouvelle adresse IP du premier appareil
   * @return renvoie <code>true</code> si la valeur a bien été modifiée, <code>false</code> sinon
   */
  public boolean modifierPremiereAdresseIpAppareilUsineReseau(int nouvelleAdresseIp) {
    monUsineReseau.setIpPremierAppareil(nouvelleAdresseIp);
    return monUsineReseau.getIpPremierAppareil() == nouvelleAdresseIp ? true : false;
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
