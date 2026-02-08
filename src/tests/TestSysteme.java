package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import facade.Systeme;
import org.junit.jupiter.api.Test;

class TestSysteme {

  @Test
  void testCreerSysteme() {
    Systeme monSysteme1 = Systeme.getSysteme();
    Systeme monSysteme2 = Systeme.getSysteme();
    assertTrue(monSysteme1 != null);
    assertTrue(monSysteme2 != null);
    assertEquals(monSysteme1, monSysteme2);
  }

}
