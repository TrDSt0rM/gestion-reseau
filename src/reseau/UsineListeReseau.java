package reseau;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/**
 * Classe permettant de lire un fichier JSON de réseau et de les instanciers.
 *
 * @author alex.plociennik
 */
public class UsineListeReseau {

  /**
   * attribut de type UsineReseau pour utiliser les méthodes de la classe.
   */
  private UsineReseau usineReseau;

  /**
   * Lis un fichier JSON et créer une liste de réseau à partir de ce fichier.
   *
   * @param nomFichier le nom du fichier à lire
   * @return la liste de réseau créer
   * @throws FileNotFoundException si la fichier ne peut pas être lu
   */
  public List<Reseau> createListeReseau(File nomFichier) throws FileNotFoundException {
    List<Reseau> maListeReseau = new ArrayList<Reseau>();

    FileReader reader = new FileReader(nomFichier);
    JSONObject reseauObjet = new JSONObject(new JSONTokener(reader));

    Iterator<String> entries = reseauObjet.keys();
    // Affichage des noms du répertoire
    while (entries.hasNext()) {
      String entryKey = entries.next();
      JSONObject reseauElement = reseauObjet.getJSONObject(entryKey);
      String nomReseau = reseauElement.getString("nom");
      List<Integer> adresseReseau = new ArrayList<Integer>();
      JSONArray tab = reseauElement.getJSONArray("adresse");
      for (Object o : tab) {
        Integer octet = (Integer) o;
        adresseReseau.add(octet);
      }
      Integer[] adresseReseauTab = (Integer[]) adresseReseau.toArray();
      int masque = reseauElement.getInt("masque");
      int nombreMachine = reseauElement.getInt("nombreMachine");
      int nombreSwitch = reseauElement.getInt("nombreSwitch");
      switch (reseauElement.length()) {
        case 4: 
          {
          maListeReseau
              .add(usineReseau.createSalleTp(nomReseau, adresseReseauTab, masque, nombreMachine));
          break;
          }
        case 5: 
          {
          maListeReseau.add(usineReseau.createReseau(nomReseau, adresseReseauTab, masque,
              nombreSwitch, nombreMachine));
          break;
          }
        default:
          throw new IllegalArgumentException("Unexpected value: " + reseauElement.length());
      }

    }

    return null;


  }

  /**
   * Constructeur d'une instance d'UsineListeReseau.
   *
   * @param usineReseau l'instance d'UsineReseau pour utiliser ses méthodes.
   */
  public UsineListeReseau(UsineReseau usineReseau) {
    super();
    this.usineReseau = usineReseau;
  }
}
