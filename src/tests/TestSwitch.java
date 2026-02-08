package tests;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import metier.Machine;
import metier.Switch;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de test unitaire pour la classe Switch.
 * 
 * @author alex.plociennik
 * @see metier.Switch
 */
class TestSwitch {

  private Switch switchReseau;

  @BeforeEach
  void setUp() {
    // Initialisation avant chaque test si nécessaire
  }

  @Test
  void testConstructeur() {
    switchReseau = new Switch(50, true);

    assertNotNull(switchReseau);
    assertEquals(50, switchReseau.getNumeroIp());
    assertTrue(switchReseau.getEstManage());
    assertNotNull(switchReseau.getLesMachines());
    assertEquals(0, switchReseau.getLesMachines().size());
  }

  @Test
  void testConstructeurSwitchNonManage() {
    switchReseau = new Switch(75, false);

    assertFalse(switchReseau.getEstManage());
    assertEquals(75, switchReseau.getNumeroIp());
  }

  @Test
  void testGetNumeroIp() {
    switchReseau = new Switch(100, true);

    Integer result = switchReseau.getNumeroIp();

    assertEquals(100, result);
  }

  @Test
  void testSetNumeroIp() {
    switchReseau = new Switch(50, true);

    switchReseau.setNumeroIp(80);

    assertEquals(80, switchReseau.getNumeroIp());
  }

  @Test
  void testGetEstManage() {
    switchReseau = new Switch(50, true);

    Boolean result = switchReseau.getEstManage();

    assertTrue(result);
  }

  @Test
  void testSetEstManage() {
    switchReseau = new Switch(50, true);

    switchReseau.setEstManage(false);

    assertFalse(switchReseau.getEstManage());
  }

  @Test
  void testAjouterMachine() {
    switchReseau = new Switch(50, true);
    Machine machine = new Machine(150, "TestMachine", switchReseau);

    boolean result = switchReseau.ajouterMachine(machine);

    assertTrue(result);
    assertEquals(1, switchReseau.getLesMachines().size());
    assertTrue(switchReseau.getLesMachines().contains(machine));
  }

  @Test
  void testAjouterPlusieursMachines() {
    switchReseau = new Switch(50, true);
    Machine machine1 = new Machine(150, "Machine1", switchReseau);
    Machine machine2 = new Machine(151, "Machine2", switchReseau);
    Machine machine3 = new Machine(152, "Machine3", switchReseau);

    switchReseau.ajouterMachine(machine1);
    switchReseau.ajouterMachine(machine2);
    switchReseau.ajouterMachine(machine3);

    assertEquals(3, switchReseau.getLesMachines().size());
    assertTrue(switchReseau.getLesMachines().contains(machine1));
    assertTrue(switchReseau.getLesMachines().contains(machine2));
    assertTrue(switchReseau.getLesMachines().contains(machine3));
  }

  @Test
  void testAjouterMemeMachineDeuxFois() {
    switchReseau = new Switch(50, true);
    Machine machine = new Machine(150, "Machine1", switchReseau);
    switchReseau.ajouterMachine(machine);

    boolean result = switchReseau.ajouterMachine(machine);

    assertFalse(result);
    assertEquals(1, switchReseau.getLesMachines().size());
  }

  @Test
  void testGetLesMachines() {
    switchReseau = new Switch(50, true);
    Machine machine1 = new Machine(150, "Machine1", switchReseau);
    Machine machine2 = new Machine(151, "Machine2", switchReseau);
    switchReseau.ajouterMachine(machine1);
    switchReseau.ajouterMachine(machine2);

    var machines = switchReseau.getLesMachines();

    assertEquals(2, machines.size());
  }

  @Test
  void testNumeroIpLimiteInferieure() {
    switchReseau = new Switch(10, true);

    assertEquals(10, switchReseau.getNumeroIp());
  }

  @Test
  void testNumeroIpLimiteSuperieure() {
    switchReseau = new Switch(127, true);
    
    assertEquals(127, switchReseau.getNumeroIp());
  }

  @Test
  void testSwitchManageAvecMachines() {
    switchReseau = new Switch(50, true);

    for (int i = 128; i <= 135; i++) {
      Machine machine = new Machine(i, "Machine" + i, switchReseau);
      switchReseau.ajouterMachine(machine);
    }

    assertEquals(8, switchReseau.getLesMachines().size());
    assertTrue(switchReseau.getEstManage());
  }

  @Test
  void testSwitchNonManageSansMachine() {
    switchReseau = new Switch(100, false);

    assertFalse(switchReseau.getEstManage());
    assertEquals(0, switchReseau.getLesMachines().size());
  }
}
