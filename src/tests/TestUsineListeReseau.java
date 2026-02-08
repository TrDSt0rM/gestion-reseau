package tests;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import constructeur.UsineListeReseau;
import constructeur.UsineReseau;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import metier.Reseau;
import org.json.JSONException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import verification.ErreurReseau;
import verification.ResultatCreation;
import verification.VerifierReseau;


class TestUsineListeReseau {

  /**
   * Instance de la classe VerifierReseau pour faire les tests.
   */
  private VerifierReseau monVerificateur;

  /**
   * Instance de la classe UsineListeReseau pour utiliser la factory est créé des réseaux.
   */
  private UsineListeReseau monUsineListeReseau;

  /**
   * Instance de la classe UsineReseau pour utiliser la factory est créé des réseaux.
   */
  private UsineReseau monUsineReseau;

  /**
   * Objet de type ResultatCreation qui contient la liste des réseaux créés et la liste de liste
   * ErreurReseau des réseaux créés par la factory.
   */
  private ResultatCreation monResultat;

  /**
   * liste de toutes les erreurs de tous les réseaux lors de la création de réseau à l'aide d'un
   * fichier json.
   */
  private List<List<ErreurReseau>> mesListesErreurs;

  @BeforeEach
  void setUp() throws Exception {
    // Instances pour utiliser les classes VerifierReseau et UsineResau
    monVerificateur = new VerifierReseau();
    monUsineReseau = new UsineReseau();
    monUsineListeReseau = new UsineListeReseau(monUsineReseau);

    // Instanciation de listes
    mesListesErreurs = new ArrayList<List<ErreurReseau>>();
    // Instanciation de monResultat
    monResultat = new ResultatCreation();

  }

  @Test
  void testUsineListeReseauAvec1Reseau() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/mono_reseau.json");

    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());

    Reseau leReseauCree = monResultat.getReseaux().get(0);
    assertTrue(leReseauCree.getNom().equals("Salle TP A"));
    assertTrue(leReseauCree.getMasqueSousReseau() == 24);
    assertTrue(leReseauCree.getLesMachines().size() == 10);
    assertTrue(leReseauCree.getAdresseText().equals("192.168.1.0"));

    assertEquals(monResultat.getErreurs().size(), 1);
    assertTrue(monResultat.getErreurs().get(0).isEmpty());

    mesListesErreurs =
        monVerificateur.verificationReseau(monResultat.getReseaux(), new ArrayList<Reseau>());
    assertEquals(mesListesErreurs.size(), 1);
    System.out.println("testMonoReseau : " + mesListesErreurs.toString());
    for (List<ErreurReseau> maListeErreur : mesListesErreurs) {
      for (ErreurReseau err : maListeErreur) {
        assertTrue(err.equals(ErreurReseau.AUCUNE_ERREUR));
      }
    }
  }

  @Test
  void testUsineListeReseauAvecPlusieursReseaux() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/multi_reseau.json");

    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    // création des réseaux et des listes de listes d'erreur.
    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());
    assertEquals(4, monResultat.getReseaux().size());

    // vérification du réseau 0
    Reseau leReseau0 = monResultat.getReseaux().get(0);
    assertEquals("Salle TP A", leReseau0.getNom());
    assertEquals(24, leReseau0.getMasqueSousReseau());
    assertEquals(30, leReseau0.getLesMachines().size());
    assertEquals(1, leReseau0.getLesSwitchs().size());
    assertEquals("192.168.1.0", leReseau0.getAdresseText());

    // vérification du réseau 1
    Reseau leReseau1 = monResultat.getReseaux().get(1);
    assertEquals("Salle TP B", leReseau1.getNom());
    assertEquals(24, leReseau1.getMasqueSousReseau());
    assertEquals(25, leReseau1.getLesMachines().size());
    assertEquals(1, leReseau1.getLesSwitchs().size());
    assertEquals("192.168.2.0", leReseau1.getAdresseText());

    // vérification du réseau 2
    Reseau leReseau2 = monResultat.getReseaux().get(2);
    assertEquals("Réseau Entreprise", leReseau2.getNom());
    assertEquals(16, leReseau2.getMasqueSousReseau());
    assertEquals(100, leReseau2.getLesMachines().size());
    assertEquals(5, leReseau2.getLesSwitchs().size());
    assertEquals("10.0.0.0", leReseau2.getAdresseText());

    // vérification du réseau 3
    Reseau leReseau3 = monResultat.getReseaux().get(3);
    assertEquals("Réseau Informatique", leReseau3.getNom());
    assertEquals(25, leReseau3.getMasqueSousReseau());
    assertEquals(50, leReseau3.getLesMachines().size());
    assertEquals(3, leReseau3.getLesSwitchs().size());
    assertEquals("172.16.0.0", leReseau3.getAdresseText());

    // vérification qu'aucune erreur json est apparue
    assertEquals(monResultat.getErreurs().size(), 4);
    for (int i = 0; i < monResultat.getErreurs().size(); i++) {
      assertTrue(monResultat.getErreurs().get(i).isEmpty());
    }

    // vérification que les réseaux créés ne possèdent aucune erreur
    mesListesErreurs =
        monVerificateur.verificationReseau(monResultat.getReseaux(), new ArrayList<Reseau>());
    assertEquals(mesListesErreurs.size(), 4);
    System.out.println("testMultiReseau : " + mesListesErreurs.toString());
    for (List<ErreurReseau> maListeErreur : mesListesErreurs) {
      for (ErreurReseau err : maListeErreur) {
        assertTrue(err.equals(ErreurReseau.AUCUNE_ERREUR));
      }
    }
  }

  @Test
  void testUsineListeReseauAvecUnReseauEnDoublon() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/doublon_reseau.json");

    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    // création des réseaux et des listes de listes d'erreur.
    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());
    assertTrue(monResultat.getReseaux().size() == 4);

    // vérification du réseau 0
    Reseau leReseau0 = monResultat.getReseaux().get(0);
    assertEquals(leReseau0.getNom(), "Salle TP A");
    assertEquals(leReseau0.getMasqueSousReseau(), 24);
    assertEquals(leReseau0.getLesMachines().size(), 30);
    assertEquals(leReseau0.getLesSwitchs().size(), 1);
    assertEquals(leReseau0.getAdresseText(), "192.168.1.0");

    // vérification du réseau 1
    Reseau leReseau1 = monResultat.getReseaux().get(1);
    assertEquals(leReseau1.getNom(), "Salle TP B");
    assertEquals(leReseau1.getMasqueSousReseau(), 24);
    assertEquals(leReseau1.getLesMachines().size(), 25);
    assertEquals(leReseau1.getLesSwitchs().size(), 1);
    assertEquals(leReseau1.getAdresseText(), "192.168.2.0");

    // vérification du réseau 2
    Reseau leReseau2 = monResultat.getReseaux().get(2);
    assertEquals(leReseau2.getNom(), "Salle TP C");
    assertEquals(leReseau2.getMasqueSousReseau(), 24);
    assertEquals(leReseau2.getLesMachines().size(), 25);
    assertEquals(leReseau2.getLesSwitchs().size(), 1);
    assertEquals(leReseau2.getAdresseText(), "192.168.2.0");

    // vérification du réseau 3
    Reseau leReseau3 = monResultat.getReseaux().get(3);
    assertEquals("Reseau entreprise", leReseau3.getNom());
    assertEquals(24, leReseau3.getMasqueSousReseau());
    assertEquals(25, leReseau3.getLesMachines().size());
    assertEquals(2, leReseau3.getLesSwitchs().size());
    assertEquals("192.168.1.0", leReseau3.getAdresseText());

    // vérification qu'aucune erreur json est apparue
    assertEquals(monResultat.getErreurs().size(), 4);
    for (int i = 0; i < monResultat.getErreurs().size(); i++) {
      assertTrue(monResultat.getErreurs().get(i).isEmpty());
    }

    // vérification que les réseaux créés ne possèdent aucune erreur
    mesListesErreurs =
        monVerificateur.verificationReseau(monResultat.getReseaux(), new ArrayList<Reseau>());
    assertEquals(mesListesErreurs.size(), 4);
    System.out.println("testDoublonReseau : " + mesListesErreurs.toString());

    List<ErreurReseau> uneListeErreur0 = mesListesErreurs.get(0);
    assertEquals(1, uneListeErreur0.size());
    assertEquals(ErreurReseau.AUCUNE_ERREUR, uneListeErreur0.get(0));

    List<ErreurReseau> uneListeErreur1 = mesListesErreurs.get(1);
    assertEquals(1, uneListeErreur1.size());
    assertEquals(ErreurReseau.AUCUNE_ERREUR, uneListeErreur1.get(0));

    List<ErreurReseau> uneListeErreur2 = mesListesErreurs.get(2);
    assertEquals(1, uneListeErreur2.size());
    assertEquals(ErreurReseau.ADRESSE_DEJA_UTILISEE, uneListeErreur2.get(0));

    List<ErreurReseau> uneListeErreur3 = mesListesErreurs.get(3);
    assertEquals(1, uneListeErreur3.size());
    assertEquals(ErreurReseau.ADRESSE_DEJA_UTILISEE, uneListeErreur3.get(0));
  }

  @Test
  void testCleManquante() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/cle_manquante.json");

    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    // création des réseaux et des listes de listes d'erreur.
    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());
    assertEquals(1, monResultat.getReseaux().size());
    assertEquals(null, monResultat.getReseaux().get(0));

    // vérification qu'une erreur json est apparue
    assertEquals(monResultat.getErreurs().size(), 1);
    List<ErreurReseau> uneListeErreur = monResultat.getErreurs().get(0);
    assertEquals(ErreurReseau.AUCUNE_CLE_MACHINE, uneListeErreur.get(0));
    System.out.println("testCleMaquante : " + uneListeErreur.toString());
  }

  @Test
  void testCleSupplementaire() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/cle_supplementaire.json");
    
    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());

    Reseau leReseauCree = monResultat.getReseaux().get(0);
    assertEquals("Salle TP A", leReseauCree.getNom());
    assertEquals(24, leReseauCree.getMasqueSousReseau());
    assertEquals(10, leReseauCree.getLesMachines().size());
    assertEquals("192.168.1.0", leReseauCree.getAdresseText());

    assertEquals(monResultat.getErreurs().size(), 1);
    assertTrue(monResultat.getErreurs().get(0).isEmpty());

    mesListesErreurs =
        monVerificateur.verificationReseau(monResultat.getReseaux(), new ArrayList<Reseau>());
    assertEquals(mesListesErreurs.size(), 1);
    System.out.println("testCleSupplementaire : " + mesListesErreurs.toString());
    for (List<ErreurReseau> maListeErreur : mesListesErreurs) {
      for (ErreurReseau err : maListeErreur) {
        assertEquals(ErreurReseau.AUCUNE_ERREUR, err);
      }
    }
  }

  @Test
  void testReseauAdresseInvalide() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/mauvais_reseau.json");
    
    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());

    Reseau leReseauCree = monResultat.getReseaux().get(0);
    assertEquals("Salle TP Z", leReseauCree.getNom());
    assertEquals(24, leReseauCree.getMasqueSousReseau());
    assertEquals(30, leReseauCree.getLesMachines().size());
    assertEquals(2, leReseauCree.getLesSwitchs().size());
    assertEquals("192.168.1.0.12", leReseauCree.getAdresseText());

    assertEquals(monResultat.getErreurs().size(), 1);
    assertTrue(monResultat.getErreurs().get(0).isEmpty());

    mesListesErreurs =
        monVerificateur.verificationReseau(monResultat.getReseaux(), new ArrayList<Reseau>());
    assertEquals(mesListesErreurs.size(), 1);
    System.out.println("testAdresseInvalide : " + mesListesErreurs.toString());
    for (List<ErreurReseau> maListeErreur : mesListesErreurs) {
      for (ErreurReseau err : maListeErreur) {
        assertEquals(ErreurReseau.ADRESSE_TAILLE_INVALIDE, err);
      }
    }
  }

  @Test
  void testFichierJsosnErreurTypage() throws FileNotFoundException, JSONException {
    File monFichier = new File("ressources/erreur_typage.json");
    
    assertDoesNotThrow(() -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);;
      assertNotNull(monResultat);
    });

    monResultat = monUsineListeReseau.createListeReseau(monFichier);
    assertFalse(monResultat.getReseaux().isEmpty());
    assertEquals(1, monResultat.getReseaux().size());
    assertEquals(null, monResultat.getReseaux().get(0));

    // Verifie qu'une erreur json est apparue
    assertEquals(monResultat.getErreurs().size(), 1);    
    List<ErreurReseau> uneListeErreur = monResultat.getErreurs().get(0);
    assertEquals(ErreurReseau.TYPE_ADRESSE_INVALIDE, uneListeErreur.get(0));
    System.out.println("testErreurTypage : " + uneListeErreur.toString());

  }

  @Test
  void testFichierJsosnErreurSyntaxe() {
    File monFichier = new File("ressources/mauvaise_syntaxe.json");
    assertThrows(JSONException.class, () -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);
    });
  }

  @Test
  void testFichierInexistant() {
    File monFichier = new File("ressources/mon_fichier_inexistant");
    assertThrows(FileNotFoundException.class, () -> {
      monResultat = monUsineListeReseau.createListeReseau(monFichier);
    });
    assertTrue(monResultat.getReseaux().isEmpty());
    assertTrue(monResultat.getErreurs().isEmpty());
  }
}
