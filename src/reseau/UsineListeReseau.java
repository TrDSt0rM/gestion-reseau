package reseau;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

/**
 * Classe permettant de lire un fichier JSON de réseau et de les instanciers.
 *
 * @author alex.plociennik
 */
public class UsineListeReseau {

  /**
   * 
   * @param fichier
   * @return
   * @throws FileNotFoundException 
   */
  public List<Reseau> create(File nomFichier) throws FileNotFoundException {
    FileReader reader = new FileReader(nomFichier);
    
    return null;
    
    
  }
}