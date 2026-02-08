package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import reseau.UsineReseau;

class TestFactory {

  @Test
  void testCreerUsineReseau() {
    UsineReseau monUsine = UsineReseau.getUsineReseau();
    UsineReseau monUsineEnDouble = UsineReseau.getUsineReseau();
    assertTrue(monUsine != null);
    assertTrue(monUsineEnDouble != null);
    assertEquals(monUsine, monUsineEnDouble);
  }
  
  @Test 
  void testCreerReseau(){
    
  }

}
