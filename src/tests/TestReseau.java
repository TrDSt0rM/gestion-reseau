package tests;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import metier.Machine;
import metier.Reseau;
import metier.Switch;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de test unitaire pour la classe Reseau.
 *
 * @author alex.plociennik
 * @see metier.Reseau
 */
class TestReseau {

  private Reseau reseau;
  private Set<Machine> machines;
  private List<Switch> switchs;
  private Integer[] adresse;

  @BeforeEach
  void setUp() {
    // Création des switchs
    Switch switch1 = new Switch(10, true);
    Switch switch2 = new Switch(20, false);

    switchs = new ArrayList<>();
    switchs.add(switch1);
    switchs.add(switch2);

    // Création des machines
    Machine machine1 = new Machine(150, "Machine1", switch1);
    Machine machine2 = new Machine(151, "Machine2", switch2);

    machines = new HashSet<>();
    machines.add(machine1);
    machines.add(machine2);

    // Adresse réseau
    adresse = new Integer[] {192, 168, 1};
  }

  @Test
  void testConstructeur() {
    String nom = "Reseau-Entreprise";
    Integer passerelle = 1;
    Integer masque = 24;

    reseau = new Reseau(nom, adresse, passerelle, masque, machines, switchs);

    assertNotNull(reseau);
    assertEquals("Reseau-Entreprise", reseau.getNom());
    assertArrayEquals(new Integer[] {192, 168, 1}, reseau.getAdresseOctet());
    assertEquals(1, reseau.getPasserelle());
    assertEquals(24, reseau.getMasqueSousReseau());
    assertEquals(2, reseau.getLesMachines().size());
    assertEquals(2, reseau.getLesSwitchs().size());
  }

  @Test
  void testGetNom() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    String result = reseau.getNom();

    assertEquals("Reseau-Test", result);
  }

  @Test
  void testSetNom() {
    reseau = new Reseau("Ancien-Nom", adresse, 1, 24, machines, switchs);

    reseau.setNom("Nouveau-Nom");

    assertEquals("Nouveau-Nom", reseau.getNom());
  }

  @Test
  void testGetAdresseOctet() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    Integer[] result = reseau.getAdresseOctet();

    assertArrayEquals(new Integer[] {192, 168, 1}, result);
  }

  @Test
  void testSetAdresseOctet() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
    Integer[] nouvelleAdresse = new Integer[] {10, 0, 0};

    reseau.setAdresseOctet(nouvelleAdresse);

    assertArrayEquals(new Integer[] {10, 0, 0}, reseau.getAdresseOctet());
  }

  @Test
  void testGetPasserelle() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    Integer result = reseau.getPasserelle();

    assertEquals(1, result);
  }

  @Test
  void testSetPasserelle() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    reseau.setPasserelle(254);

    assertEquals(254, reseau.getPasserelle());
  }

  @Test
  void testGetMasqueSousReseau() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    Integer result = reseau.getMasqueSousReseau();

    assertEquals(24, result);
  }

  @Test
  void testSetMasqueSousReseau() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    reseau.setMasqueSousReseau(16);

    assertEquals(16, reseau.getMasqueSousReseau());
  }

  @Test
  void testGetLesMachines() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    Set<Machine> result = reseau.getLesMachines();

    assertEquals(2, result.size());
  }

  @Test
  void testGetLesSwitchs() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    List<Switch> result = reseau.getLesSwitchs();

    assertEquals(2, result.size());
  }

  @Test
  void testGetAdresseText() {
    reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);

    String result = reseau.getAdresseText();

    assertNotNull(result);
    assertTrue(result.contains("192"));
    assertTrue(result.contains("168"));
    assertTrue(result.contains("1"));
  }

  @Test
  void testReseauAvecMachinesVides() {
    Set<Machine> machinesVides = new HashSet<>();

    reseau = new Reseau("Reseau-Vide", adresse, 1, 24, machinesVides, switchs);

    assertEquals(0, reseau.getLesMachines().size());
    assertEquals(2, reseau.getLesSwitchs().size());
  }

  @Test
  void testReseauAvecSwitchsVides() {
    List<Switch> switchsVides = new ArrayList<>();

    reseau = new Reseau("Reseau-Sans-Switch", adresse, 1, 24, machines, switchsVides);

    assertEquals(2, reseau.getLesMachines().size());
    assertEquals(0, reseau.getLesSwitchs().size());
  }

  @Test
  void testAdresseDifferente() {
    Integer[] adresseComplete = new Integer[] {10, 20, 30};

    reseau = new Reseau("Reseau-Test", adresseComplete, 1, 24, machines, switchs);

    assertArrayEquals(new Integer[] {10, 20, 30}, reseau.getAdresseOctet());
  }

  @Test
  void testMasqueDifferents() {
    Reseau reseau16 = new Reseau("Reseau-16", adresse, 1, 16, machines, switchs);
    Reseau reseau8 = new Reseau("Reseau-8", adresse, 1, 8, machines, switchs);

    assertEquals(16, reseau16.getMasqueSousReseau());
    assertEquals(8, reseau8.getMasqueSousReseau());
  }

  @Test
  void testReseauComplet() {
    // Création d'un réseau complet
    Switch sw1 = new Switch(10, true);
    Machine m1 = new Machine(150, "Serveur-Web", sw1);
    Machine m2 = new Machine(151, "Serveur-BDD", sw1);
    sw1.ajouterMachine(m1);
    sw1.ajouterMachine(m2);
    
    Switch sw2 = new Switch(20, true);
    Machine m3 = new Machine(152, "Client-1", sw2);
    sw2.ajouterMachine(m3);
    
    Switch sw3 = new Switch(30, false);
    Machine m4 = new Machine(153, "Client-2", sw3);
    sw3.ajouterMachine(m4);

    Set<Machine> toutesLesMachines = new HashSet<>();
    toutesLesMachines.add(m1);
    toutesLesMachines.add(m2);
    toutesLesMachines.add(m3);
    toutesLesMachines.add(m4);

    List<Switch> tousLesSwitchs = new ArrayList<>();
    tousLesSwitchs.add(sw1);
    tousLesSwitchs.add(sw2);
    tousLesSwitchs.add(sw3);

    Integer[] adresseReseau = new Integer[] {192, 168, 10};

    reseau =
        new Reseau("Reseau-Production", adresseReseau, 1, 24, toutesLesMachines, tousLesSwitchs);

    assertEquals("Reseau-Production", reseau.getNom());
    assertEquals(4, reseau.getLesMachines().size());
    assertEquals(3, reseau.getLesSwitchs().size());
    assertEquals(2, sw1.getLesMachines().size());
    assertEquals(1, sw2.getLesMachines().size());
    assertEquals(1, sw3.getLesMachines().size());
  }
}
