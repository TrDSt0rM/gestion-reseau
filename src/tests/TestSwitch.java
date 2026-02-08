package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import reseau.Machine;
import reseau.Switch;

/**
 * Classe de test unitaire pour la classe Switch.
 */
class TestSwitch {

    private Switch switchReseau;
    
    @BeforeEach
    void setUp() {
        // Initialisation avant chaque test si nécessaire
    }
    
    @Test
    void testConstructeur() {
        // Given & When
        switchReseau = new Switch(50, true);
        
        // Then
        assertNotNull(switchReseau);
        assertEquals(50, switchReseau.getNumeroIp());
        assertTrue(switchReseau.getEstManage());
        assertNotNull(switchReseau.getLesMachines());
        assertEquals(0, switchReseau.getLesMachines().size());
    }
    
    @Test
    void testConstructeurSwitchNonManage() {
        // Given & When
        switchReseau = new Switch(75, false);
        
        // Then
        assertFalse(switchReseau.getEstManage());
        assertEquals(75, switchReseau.getNumeroIp());
    }
    
    @Test
    void testGetNumeroIp() {
        // Given
        switchReseau = new Switch(100, true);
        
        // When
        Integer result = switchReseau.getNumeroIp();
        
        // Then
        assertEquals(100, result);
    }
    
    @Test
    void testSetNumeroIp() {
        // Given
        switchReseau = new Switch(50, true);
        
        // When
        switchReseau.setNumeroIp(80);
        
        // Then
        assertEquals(80, switchReseau.getNumeroIp());
    }
    
    @Test
    void testGetEstManage() {
        // Given
        switchReseau = new Switch(50, true);
        
        // When
        Boolean result = switchReseau.getEstManage();
        
        // Then
        assertTrue(result);
    }
    
    @Test
    void testSetEstManage() {
        // Given
        switchReseau = new Switch(50, true);
        
        // When
        switchReseau.setEstManage(false);
        
        // Then
        assertFalse(switchReseau.getEstManage());
    }
    
    @Test
    void testAjouterMachine() {
        // Given
        switchReseau = new Switch(50, true);
        Machine machine = new Machine(150, "TestMachine", switchReseau);
        
        // When
        boolean result = switchReseau.ajouterMachine(machine);
        
        // Then
        assertTrue(result);
        assertEquals(1, switchReseau.getLesMachines().size());
        assertTrue(switchReseau.getLesMachines().contains(machine));
    }
    
    @Test
    void testAjouterPlusieursMachines() {
        // Given
        switchReseau = new Switch(50, true);
        Machine machine1 = new Machine(150, "Machine1", switchReseau);
        Machine machine2 = new Machine(151, "Machine2", switchReseau);
        Machine machine3 = new Machine(152, "Machine3", switchReseau);
        
        // When
        switchReseau.ajouterMachine(machine1);
        switchReseau.ajouterMachine(machine2);
        switchReseau.ajouterMachine(machine3);
        
        // Then
        assertEquals(3, switchReseau.getLesMachines().size());
        assertTrue(switchReseau.getLesMachines().contains(machine1));
        assertTrue(switchReseau.getLesMachines().contains(machine2));
        assertTrue(switchReseau.getLesMachines().contains(machine3));
    }
    
    @Test
    void testAjouterMemeMachineDeuxFois() {
        // Given
        switchReseau = new Switch(50, true);
        Machine machine = new Machine(150, "Machine1", switchReseau);
        switchReseau.ajouterMachine(machine);
        
        // When - Tentative d'ajouter la même machine
        boolean result = switchReseau.ajouterMachine(machine);
        
        // Then - Le Set ne permet pas les doublons
        assertFalse(result);
        assertEquals(1, switchReseau.getLesMachines().size());
    }
    
    @Test
    void testGetLesMachines() {
        // Given
        switchReseau = new Switch(50, true);
        Machine machine1 = new Machine(150, "Machine1", switchReseau);
        Machine machine2 = new Machine(151, "Machine2", switchReseau);
        switchReseau.ajouterMachine(machine1);
        switchReseau.ajouterMachine(machine2);
        
        // When
        var machines = switchReseau.getLesMachines();
        
        // Then
        assertEquals(2, machines.size());
    }
    
    @Test
    void testNumeroIpLimiteInferieure() {
        // Given - Limite inférieure (10)
        switchReseau = new Switch(10, true);
        
        // Then
        assertEquals(10, switchReseau.getNumeroIp());
    }
    
    @Test
    void testNumeroIpLimiteSuperieure() {
        // Given - Limite supérieure (127)
        switchReseau = new Switch(127, true);
        
        // Then
        assertEquals(127, switchReseau.getNumeroIp());
    }
    
    @Test
    void testSwitchManageAvecMachines() {
        // Given
        switchReseau = new Switch(50, true);
        
        // When
        for (int i = 128; i <= 135; i++) {
            Machine machine = new Machine(i, "Machine" + i, switchReseau);
            switchReseau.ajouterMachine(machine);
        }
        
        // Then
        assertEquals(8, switchReseau.getLesMachines().size());
        assertTrue(switchReseau.getEstManage());
    }
    
    @Test
    void testSwitchNonManageSansMachine() {
        // Given
        switchReseau = new Switch(100, false);
        
        // Then
        assertFalse(switchReseau.getEstManage());
        assertEquals(0, switchReseau.getLesMachines().size());
    }
}