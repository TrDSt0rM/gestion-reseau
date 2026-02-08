package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import constructeur.UsineReseau;
import java.util.ArrayList;
import java.util.List;
import metier.Reseau;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import verification.ErreurReseau;
import verification.VerifierReseau;

/**
 * Classe de test unitaire pour la classe VerifierReseau.
 *
 * @author alex.plociennik
 * @see verification.VerifierReseau
 */
class TestVerifierReseau {
  /**
   * Instance de la classe VerifierReseau pour faire les tests.
   */
  private VerifierReseau monVerificateur;

  /**
   * Instance de la classe UsineReseau pour utiliser la factory est créé des réseaux.
   */
  private UsineReseau monUsineReseau;

  /**
   * Instances de la classe Reseau pour faire les tests.
   */
  private Reseau monReseauComplet;
  private Reseau monReseauComplet2;
  private Reseau monReseauComplet3;

  /**
   * un réseau avec 200 appareils.
   */
  private Reseau monReseau200Appareils;

  /**
   * un réseau avec 300 appareils.
   */
  private Reseau monReseau300Appareils;

  /**
   * un réseau sans machine et sans switch.
   */
  private Reseau monReseauSansAppareil;

  /**
   * Tableaux d'adresse pour les tests.
   */
  private Integer[] adresseValide;
  private Integer[] adresseValide2;
  private Integer[] adresseValide3;
  private Integer[] adresseInvalide3octet;
  private Integer[] adresseInvalide5octet;
  private Integer[] adresseInvalideOctetNegatif;
  private Integer[] adresseInvalideOctetSuperieur;

  /**
   * Différentes listes de réseaux pour les tests.
   */
  private List<Reseau> monReseauDejaVerifie;
  private List<Reseau> mesReseauxDejaVerifies;

  /**
   * Instance de liste de Type ErreurReseau pour stocker les erreurs obtenues.
   */
  private List<ErreurReseau> reponse;
  private List<List<ErreurReseau>> listeReponses;

  @BeforeEach
  void setUp() throws Exception {
    // Instances pour utiliser les classes VerifierReseau et UsineResau
    monVerificateur = new VerifierReseau();
    monUsineReseau = new UsineReseau();

    // création des différentes adresses IP.
    adresseValide = new Integer[] {192, 168, 255, 0};
    adresseValide2 = new Integer[] {192, 168, 1, 0};
    adresseValide3 = new Integer[] {192, 168, 18, 0};
    adresseInvalide3octet = new Integer[] {192, 168, 1};
    adresseInvalide5octet = new Integer[] {192, 168, 1, 1, 0};
    adresseInvalideOctetNegatif = new Integer[] {192, 168, 1, -1};
    adresseInvalideOctetSuperieur = new Integer[] {192, 168, 1, 256};

    // création des différents réseaux.
    monReseauComplet = monUsineReseau.createReseau("Batiment Info", adresseValide, 2, 4);
    monReseauComplet2 = monUsineReseau.createSalleTp("Salle TP1", adresseValide2, 4);
    monReseauComplet3 = monUsineReseau.createSalleTp("Salle TP2", adresseValide3, 4);
    monReseau200Appareils = monUsineReseau.createReseau("Batiment Lettre", adresseValide, 10, 190);
    monReseau300Appareils = monUsineReseau.createReseau("Batiment Science", adresseValide, 10, 290);
    monReseauSansAppareil = monUsineReseau.createReseau("Batiment STAPS", adresseValide, 0, 0);

    // Création des différentes listes de réseaux.
    monReseauDejaVerifie = List.of(monReseauComplet);
    mesReseauxDejaVerifies = List.of(monReseauComplet2, monReseauComplet3);

    // Instanciation des listes de réponse.
    reponse = new ArrayList<ErreurReseau>();
    listeReponses = new ArrayList<List<ErreurReseau>>();
  }


  @Test
  void testVerifierNomReseau() {

    // test non vide
    monReseauComplet.setNom("");;
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE)); // Invalide
    reponse.clear();

    // test avec le caractère espace comme nom
    monReseauComplet.setNom(" ");;
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE)); // Invalide
    reponse.clear();

    // test avec un nom qui ne possède que des lettres
    monReseauComplet.setNom("Batiment info");;
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE)); // Invalide
    reponse.clear();

    // test avec un nom qui contient des chiffres et des espaces
    monReseauComplet.setNom("Réseau Salle TP1");;
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setNom("Batiment Info");
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE));

    monReseauComplet.setNom("");
    monReseauComplet.setNom("");
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE));

  }

  @Test
  void testVerifierMasqueReseau() {

    monReseauComplet.setMasqueSousReseau(-1);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(15);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(16);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(17);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(23);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(24);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(25);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(26);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(32);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Invalide
    reponse.clear();

    monReseauComplet.setMasqueSousReseau(25);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE));

    monReseauComplet.setMasqueSousReseau(32);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE));

  }

  @Test
  void testVerifierNombreAppareilMaxMasque16() {

    monReseauComplet.setMasqueSousReseau(16);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau200Appareils.setMasqueSousReseau(16);
    reponse = monVerificateur.verificationReseau(monReseau200Appareils);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau300Appareils.setMasqueSousReseau(16);
    reponse = monVerificateur.verificationReseau(monReseau300Appareils);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();
  }

  @Test
  void testVerifierNombreAppareilMaxMasque24() {

    monReseauComplet.setMasqueSousReseau(24);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau200Appareils.setMasqueSousReseau(24);
    reponse = monVerificateur.verificationReseau(monReseau200Appareils);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau300Appareils.setMasqueSousReseau(24);
    reponse = monVerificateur.verificationReseau(monReseau300Appareils);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertTrue(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

  }

  @Test
  void testVerifierNombreAppareilMaxMasque25() {

    monReseauComplet.setMasqueSousReseau(25);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau200Appareils.setMasqueSousReseau(25);
    reponse = monVerificateur.verificationReseau(monReseau200Appareils);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertTrue(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau300Appareils.setMasqueSousReseau(25);
    reponse = monVerificateur.verificationReseau(monReseau300Appareils);
    assertFalse(reponse.contains(ErreurReseau.MASQUE_INVALIDE)); // Valide
    assertTrue(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

  }

  @Test
  void testVerifierNombreAppareilMaxMasqueIncconue() {

    monReseauComplet.setMasqueSousReseau(15);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE));
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau200Appareils.setMasqueSousReseau(15);
    reponse = monVerificateur.verificationReseau(monReseau200Appareils);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE));
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

    monReseau300Appareils.setMasqueSousReseau(15);
    reponse = monVerificateur.verificationReseau(monReseau300Appareils);
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE));
    assertFalse(reponse.contains(ErreurReseau.TROP_APPAREIL));
    reponse.clear();

  }

  @Test
  void testReseauSansMachine() {

    reponse = monVerificateur.verificationReseau(monReseauSansAppareil);
    assertTrue(reponse.contains(ErreurReseau.AUCUNE_MACHINE));
    reponse.clear();

    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.AUCUNE_MACHINE));
    reponse.clear();
  }

  @Test
  void testReseauSansSwitch() {

    reponse = monVerificateur.verificationReseau(monReseauSansAppareil);
    assertTrue(reponse.contains(ErreurReseau.AUCUN_SWITCH));
    reponse.clear();

    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.AUCUN_SWITCH));
    reponse.clear();
  }

  @Test
  void testTailleAdresse() {

    monReseauComplet.setAdresseOctet(adresseInvalide3octet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.ADRESSE_TAILLE_INVALIDE));
    reponse.clear();

    monReseauComplet.setAdresseOctet(adresseValide);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.ADRESSE_TAILLE_INVALIDE));
    reponse.clear();

    monReseauComplet.setAdresseOctet(adresseInvalide5octet);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.ADRESSE_TAILLE_INVALIDE));
    reponse.clear();

  }

  @Test
  void testOctetAdresse() {

    monReseauComplet.setAdresseOctet(adresseInvalideOctetNegatif);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.OCTET_HORS_LIMITE));
    reponse.clear();

    monReseauComplet.setAdresseOctet(adresseValide);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertFalse(reponse.contains(ErreurReseau.OCTET_HORS_LIMITE));
    reponse.clear();

    monReseauComplet.setAdresseOctet(adresseInvalideOctetSuperieur);
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.contains(ErreurReseau.OCTET_HORS_LIMITE));
    reponse.clear();

  }

  @Test
  void testReseauErreurValide() {
    reponse = monVerificateur.verificationReseau(monReseauComplet);
    assertTrue(reponse.size() == 1);
    assertTrue(reponse.contains(ErreurReseau.AUCUNE_ERREUR));
    reponse.clear();
  }

  @Test
  void testReseauMultiErreur() {
    monReseau300Appareils.setNom("");
    monReseau300Appareils.setMasqueSousReseau(15);
    monReseau300Appareils.setAdresseOctet(adresseInvalide3octet);
    reponse = monVerificateur.verificationReseau(monReseau300Appareils);
    assertTrue(reponse.size() == 3);
    assertTrue(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE));
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE));
    assertTrue(reponse.contains(ErreurReseau.ADRESSE_TAILLE_INVALIDE));

    monReseauSansAppareil.setNom("");
    monReseauSansAppareil.setMasqueSousReseau(15);
    monReseauSansAppareil.setAdresseOctet(adresseInvalideOctetSuperieur);
    reponse = monVerificateur.verificationReseau(monReseauSansAppareil);
    assertTrue(reponse.size() == 5);
    assertTrue(reponse.contains(ErreurReseau.NOM_RESEAU_INVALIDE));
    assertTrue(reponse.contains(ErreurReseau.MASQUE_INVALIDE));
    assertTrue(reponse.contains(ErreurReseau.OCTET_HORS_LIMITE));
    assertTrue(reponse.contains(ErreurReseau.AUCUNE_MACHINE));
    assertTrue(reponse.contains(ErreurReseau.AUCUN_SWITCH));
  }

  @Test
  void testPlusieursReseaux() {
    List<Reseau> mesReseauxVide = new ArrayList<Reseau>();
    List<Reseau> lesReseaux = List.of(monReseauComplet, monReseauComplet2, monReseauComplet3);
    listeReponses = monVerificateur.verificationReseau(lesReseaux, mesReseauxVide);
    assertTrue(listeReponses.size() == 3);
    for (int i = 0; i < listeReponses.size(); i++) {
      List<ErreurReseau> uneListe = listeReponses.get(i);
      assertTrue(uneListe.size() == 1);
      assertTrue(uneListe.contains(ErreurReseau.AUCUNE_ERREUR));
    }
  }

  @Test
  void testReseauDoublon() {
    List<Reseau> mesReseauxVide = new ArrayList<Reseau>();
    List<Reseau> lesResauxDoublon = List.of(monReseauComplet, monReseauComplet);
    listeReponses = monVerificateur.verificationReseau(lesResauxDoublon, mesReseauxVide);
    assertTrue(listeReponses.size() == lesResauxDoublon.size());

    List<ErreurReseau> laListe0 = listeReponses.get(0);
    assertTrue(laListe0.size() == 1);
    assertTrue(laListe0.contains(ErreurReseau.AUCUNE_ERREUR));
    assertFalse(laListe0.contains(ErreurReseau.ADRESSE_DEJA_UTILISEE));

    List<ErreurReseau> laListe1 = listeReponses.get(1);
    assertTrue(laListe1.size() == 1);
    assertFalse(laListe1.contains(ErreurReseau.AUCUNE_ERREUR));
    assertTrue(laListe1.contains(ErreurReseau.ADRESSE_DEJA_UTILISEE));
  }

  @Test
  void testReseauDoublonAvecReseauInitiale() {
    List<Reseau> lesResauxDoublon = List.of(monReseauComplet);
    listeReponses = monVerificateur.verificationReseau(lesResauxDoublon, monReseauDejaVerifie);
    assertTrue(listeReponses.size() == lesResauxDoublon.size());

    List<ErreurReseau> laListe0 = listeReponses.get(0);
    assertTrue(laListe0.size() == 1);
    assertFalse(laListe0.contains(ErreurReseau.AUCUNE_ERREUR));
    assertTrue(laListe0.contains(ErreurReseau.ADRESSE_DEJA_UTILISEE));

  }

  @Test
  void testPlusieursReseauxAvecInvalide() {
    List<Reseau> mesReseauxVide = new ArrayList<Reseau>();
    List<Reseau> lesReseaux = List.of(monReseauComplet, monReseauSansAppareil);
    listeReponses = monVerificateur.verificationReseau(lesReseaux, mesReseauxVide);
    assertTrue(listeReponses.size() == lesReseaux.size());

    List<ErreurReseau> laListe0 = listeReponses.get(0);
    assertTrue(laListe0.size() == 1);
    assertTrue(laListe0.contains(ErreurReseau.AUCUNE_ERREUR));
    assertFalse(laListe0.contains(ErreurReseau.ADRESSE_DEJA_UTILISEE));

    List<ErreurReseau> laListe1 = listeReponses.get(1);
    assertTrue(laListe1.size() == 2);
    assertFalse(laListe1.contains(ErreurReseau.AUCUNE_ERREUR));
    assertTrue(laListe1.contains(ErreurReseau.AUCUNE_MACHINE));
    assertTrue(laListe1.contains(ErreurReseau.AUCUN_SWITCH));
  }

  @Test
  void testAjoutPlusieursReseauxAvecReseauInitiaux() {
    List<Reseau> lesReseaux = List.of(monReseauComplet, monReseauSansAppareil, monReseauComplet2);
    listeReponses = monVerificateur.verificationReseau(lesReseaux, mesReseauxDejaVerifies);
    assertTrue(listeReponses.size() == lesReseaux.size());

    List<ErreurReseau> laListe0 = listeReponses.get(0);
    assertTrue(laListe0.size() == 1);
    assertTrue(laListe0.contains(ErreurReseau.AUCUNE_ERREUR));
    assertFalse(laListe0.contains(ErreurReseau.ADRESSE_DEJA_UTILISEE));

    List<ErreurReseau> laListe1 = listeReponses.get(1);
    assertTrue(laListe1.size() == 2);
    assertFalse(laListe1.contains(ErreurReseau.AUCUNE_ERREUR));
    assertTrue(laListe1.contains(ErreurReseau.AUCUNE_MACHINE));
    assertTrue(laListe1.contains(ErreurReseau.AUCUN_SWITCH));
    
    List<ErreurReseau> laListe2 = listeReponses.get(2);
    assertTrue(laListe2.size() == 1);
    assertFalse(laListe2.contains(ErreurReseau.AUCUNE_ERREUR));
    assertTrue(laListe2.contains(ErreurReseau.ADRESSE_DEJA_UTILISEE));

  }

}