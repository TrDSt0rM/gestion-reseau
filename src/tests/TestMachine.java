package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reseau.Machine;
import reseau.Switch;

/**
 * Classe de test unitaire pour la classe Machine.
 *
 * @author alex.plociennik
 */
class TestMachine {

    private Switch switchTest;
    private Machine machine;
    
    @BeforeEach
    void setUp() {
        switchTest = new Switch(50, true);
    }
    
    @Test
    void testConstructeurComplet() {
        Integer numeroIp = 150;
        String nom = "Serveur-Web";
       
        machine = new Machine(numeroIp, nom, switchTest);
        
        assertNotNull(machine);
        assertEquals(150, machine.getNumeroIp());
        assertEquals("Serveur-Web", machine.getNom());
        assertEquals(switchTest, machine.getLeSwitch());
    }
    
    @Test
    void testConstructeurAvecNomParDefaut() {
        Integer numeroIp = 200;
        
        machine = new Machine(numeroIp, switchTest);
        
        assertNotNull(machine);
    }
    
    @Test
    void testGetNumeroIp() {
        machine = new Machine(192, "TestMachine", switchTest);
        
        Integer result = machine.getNumeroIp();
        
        assertEquals(192, result);
    }
    
    @Test
    void testGetNom() {
        machine = new Machine(180, "Machine-Production", switchTest);
        
        String result = machine.getNom();
       
        assertEquals("Machine-Production", result);
    }
    
    @Test
    void testGetLeSwitch() {
        machine = new Machine(150, "TestMachine", switchTest);
        
        Switch result = machine.getLeSwitch();
        
        assertEquals(switchTest, result);
        assertEquals(50, result.getNumeroIp());
    }
    
    @Test
    void testNumeroIpLimiteInferieure() {
        machine = new Machine(128, "MachineMin", switchTest);
        
        assertEquals(128, machine.getNumeroIp());
    }
    
    @Test
    void testNumeroIpLimiteSuperieure() {
        machine = new Machine(255, "MachineMax", switchTest);
        
        assertEquals(255, machine.getNumeroIp());
    }
    
    @Test
    void testPlusieursMAchinesSurMemeSwitch() {
        Machine machine1 = new Machine(150, "Machine1", switchTest);
        Machine machine2 = new Machine(151, "Machine2", switchTest);
        
        switchTest.ajouterMachine(machine1);
        switchTest.ajouterMachine(machine2);
        
        assertEquals(switchTest, machine1.getLeSwitch());
        assertEquals(switchTest, machine2.getLeSwitch());
        assertEquals(2, switchTest.getLesMachines().size());
    }
    
    @Test
    void testMachineAvecNomVide() {
        // Given
        machine = new Machine(150, "", switchTest);
        
        // Then
        assertEquals("", machine.getNom());
    }
    
    @Test
    void testMachineAvecDifferentsSwitch() {
        // Given
        Switch switch1 = new Switch(10, true);
        Switch switch2 = new Switch(20, false);
        Machine machine1 = new Machine(150, "Machine1", switch1);
        Machine machine2 = new Machine(151, "Machine2", switch2);
        
        // Then
        assertEquals(switch1, machine1.getLeSwitch());
        assertEquals(switch2, machine2.getLeSwitch());
        assertNotEquals(machine1.getLeSwitch(), machine2.getLeSwitch());
    }
}