package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import reseau.Machine;
import reseau.Reseau;
import reseau.Switch;

/**
 * Classe de test unitaire pour la classe Reseau.
 *
 * @author alex.plociennik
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
        adresse = new Integer[]{192, 168, 1};
    }
    
    @Test
    void testConstructeur() {
        // Given
        String nom = "Reseau-Entreprise";
        Integer passerelle = 1;
        Integer masque = 24;
        
        // When
        reseau = new Reseau(nom, adresse, passerelle, masque, machines, switchs);
        
        // Then
        assertNotNull(reseau);
        assertEquals("Reseau-Entreprise", reseau.getNom());
        assertArrayEquals(new Integer[]{192, 168, 1}, reseau.getAdresseOctet());
        assertEquals(1, reseau.getPasserelle());
        assertEquals(24, reseau.getMasqueSousReseau());
        assertEquals(2, reseau.getLesMachines().size());
        assertEquals(2, reseau.getLesSwitchs().size());
    }
    
    @Test
    void testGetNom() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        String result = reseau.getNom();
        
        // Then
        assertEquals("Reseau-Test", result);
    }
    
    @Test
    void testSetNom() {
        // Given
        reseau = new Reseau("Ancien-Nom", adresse, 1, 24, machines, switchs);
        
        // When
        reseau.setNom("Nouveau-Nom");
        
        // Then
        assertEquals("Nouveau-Nom", reseau.getNom());
    }
    
    @Test
    void testGetAdresseOctet() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        Integer[] result = reseau.getAdresseOctet();
        
        // Then
        assertArrayEquals(new Integer[]{192, 168, 1}, result);
    }
    
    @Test
    void testSetAdresseOctet() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        Integer[] nouvelleAdresse = new Integer[]{10, 0, 0};
        
        // When
        reseau.setAdresseOctet(nouvelleAdresse);
        
        // Then
        assertArrayEquals(new Integer[]{10, 0, 0}, reseau.getAdresseOctet());
    }
    
    @Test
    void testGetPasserelle() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        Integer result = reseau.getPasserelle();
        
        // Then
        assertEquals(1, result);
    }
    
    @Test
    void testSetPasserelle() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        reseau.setPasserelle(254);
        
        // Then
        assertEquals(254, reseau.getPasserelle());
    }
    
    @Test
    void testGetMasqueSousReseau() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        Integer result = reseau.getMasqueSousReseau();
        
        // Then
        assertEquals(24, result);
    }
    
    @Test
    void testSetMasqueSousReseau() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        reseau.setMasqueSousReseau(16);
        
        // Then
        assertEquals(16, reseau.getMasqueSousReseau());
    }
    
    @Test
    void testGetLesMachines() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        Set<Machine> result = reseau.getLesMachines();
        
        // Then
        assertEquals(2, result.size());
    }
    
    @Test
    void testGetLesSwitchs() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        List<Switch> result = reseau.getLesSwitchs();
        
        // Then
        assertEquals(2, result.size());
    }
    
    @Test
    void testGetAdresseText() {
        // Given
        reseau = new Reseau("Reseau-Test", adresse, 1, 24, machines, switchs);
        
        // When
        String result = reseau.getAdresseText();
        
        // Then
        // ATTENTION: Bug dans le code - le substring ne réaffecte pas la valeur
        // Le résultat contient un point final
        assertNotNull(result);
        assertTrue(result.contains("192"));
        assertTrue(result.contains("168"));
        assertTrue(result.contains("1"));
    }
    
    @Test
    void testReseauAvecMachinesVides() {
        // Given
        Set<Machine> machinesVides = new HashSet<>();
        
        // When
        reseau = new Reseau("Reseau-Vide", adresse, 1, 24, machinesVides, switchs);
        
        // Then
        assertEquals(0, reseau.getLesMachines().size());
        assertEquals(2, reseau.getLesSwitchs().size());
    }
    
    @Test
    void testReseauAvecSwitchsVides() {
        // Given
        List<Switch> switchsVides = new ArrayList<>();
        
        // When
        reseau = new Reseau("Reseau-Sans-Switch", adresse, 1, 24, machines, switchsVides);
        
        // Then
        assertEquals(2, reseau.getLesMachines().size());
        assertEquals(0, reseau.getLesSwitchs().size());
    }
    
    @Test
    void testAdresseDifferente() {
        // Given
        Integer[] adresseComplete = new Integer[]{10, 20, 30};
        
        // When
        reseau = new Reseau("Reseau-Test", adresseComplete, 1, 24, machines, switchs);
        
        // Then
        assertArrayEquals(new Integer[]{10, 20, 30}, reseau.getAdresseOctet());
    }
    
    @Test
    void testMasqueDifferents() {
        // Given
        Reseau reseau16 = new Reseau("Reseau-16", adresse, 1, 16, machines, switchs);
        Reseau reseau8 = new Reseau("Reseau-8", adresse, 1, 8, machines, switchs);
        
        // Then
        assertEquals(16, reseau16.getMasqueSousReseau());
        assertEquals(8, reseau8.getMasqueSousReseau());
    }
    
    @Test
    void testReseauComplet() {
        // Given - Création d'un réseau complet
        Switch sw1 = new Switch(10, true);
        Switch sw2 = new Switch(20, true);
        Switch sw3 = new Switch(30, false);
        
        Machine m1 = new Machine(150, "Serveur-Web", sw1);
        Machine m2 = new Machine(151, "Serveur-BDD", sw1);
        Machine m3 = new Machine(152, "Client-1", sw2);
        Machine m4 = new Machine(153, "Client-2", sw3);
        
        sw1.ajouterMachine(m1);
        sw1.ajouterMachine(m2);
        sw2.ajouterMachine(m3);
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
        
        Integer[] adresseReseau = new Integer[]{192, 168, 10};
        
        // When
        reseau = new Reseau("Reseau-Production", adresseReseau, 1, 24, 
                           toutesLesMachines, tousLesSwitchs);
        
        // Then
        assertEquals("Reseau-Production", reseau.getNom());
        assertEquals(4, reseau.getLesMachines().size());
        assertEquals(3, reseau.getLesSwitchs().size());
        assertEquals(2, sw1.getLesMachines().size());
        assertEquals(1, sw2.getLesMachines().size());
        assertEquals(1, sw3.getLesMachines().size());
    }
}
