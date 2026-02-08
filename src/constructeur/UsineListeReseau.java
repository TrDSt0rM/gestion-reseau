package constructeur;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import metier.Reseau;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import verification.ErreurReseau;
import verification.ResultatCreation;

/**
 * Classe permettant de lire un fichier JSON de réseau et de les instanciers grâce à la factory de
 * réseau UsineReseau.
 *
 * @author alex.plociennik
 * @see constructeur.UsineReseau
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
   * @return un compte rendu des réseaux créés ou des erreurs s'il manque au moins une clé pour un
   *         réseau
   * @throws FileNotFoundException si le fichier ne peut pas être lu
   * @throws JSONException s'il y a une erreur de syntaxe ou une clé manquante dans le fichier JSON
   */
  public ResultatCreation createListeReseau(File nomFichier)
      throws FileNotFoundException, JSONException {

    ResultatCreation resultat = new ResultatCreation();

    FileReader reader = new FileReader(nomFichier);

    // Si le JSON est mal formé, cette ligne lancera JSONException et arrêtera tout
    JSONObject reseauObjet = new JSONObject(new JSONTokener(reader));

    Iterator<String> entries = reseauObjet.keys();

    while (entries.hasNext()) {
      String entryKey = entries.next();

      // Pour chaque réseau, on essaie de le créer
      // Si erreur, on la collecte mais on continue avec les autres
      try {
        // liste qui va collecter toutes les erreurs pour un réseau
        List<ErreurReseau> lesErreurs = new ArrayList<ErreurReseau>();

        boolean cleReseauValide = true;

        JSONObject reseauElement = reseauObjet.getJSONObject(entryKey);

        // Vérifier les clés obligatoires
        if (!reseauElement.has("nom")) {
          lesErreurs.add(ErreurReseau.AUCUNE_CLE_NOM);
          cleReseauValide = false;
        }

        if (!reseauElement.has("adresse")) {
          lesErreurs.add(ErreurReseau.AUCUNE_CLE_ADRESSE);
          cleReseauValide = false;
        }

        if (!reseauElement.has("masque")) {
          lesErreurs.add(ErreurReseau.AUCUNE_CLE_MASQUE);
          cleReseauValide = false;
        }

        if (!reseauElement.has("nombreMachine")) {
          lesErreurs.add(ErreurReseau.AUCUNE_CLE_MACHINE);
          cleReseauValide = false;
        }

        // si toutes les clés sont présentes
        Reseau nouveauReseau = null;
        String nomReseau = null;

        if (cleReseauValide) {
          try {
            nomReseau = reseauElement.getString("nom");

            // Traiter l'adresse avec gestion d'erreur
            List<Integer> adresseReseau = new ArrayList<Integer>();
            JSONArray tab = reseauElement.getJSONArray("adresse");

            boolean adresseValide = true;
            for (int i = 0; i < tab.length(); i++) {
              try {
                int octet = tab.getInt(i);
                adresseReseau.add(octet);
              } catch (JSONException e) { // erreur obtenue si l'adresse n'est pas un tableau de int
                // L'élément n'est pas un entier
                lesErreurs.add(ErreurReseau.TYPE_ADRESSE_INVALIDE);
                adresseValide = false;
                break; // Arrête de traiter cette adresse
              }
            }

            if (adresseValide) {
              Integer[] adresseReseauTab = adresseReseau.toArray(new Integer[0]);

              int masque = reseauElement.getInt("masque");
              int nombreMachine = reseauElement.getInt("nombreMachine");

              usineReseau.setMonMasque(masque);

              if (reseauElement.has("nombreSwitch")) {
                int nombreSwitch = reseauElement.getInt("nombreSwitch");
                nouveauReseau = usineReseau.createReseau(nomReseau, adresseReseauTab, nombreSwitch,
                    nombreMachine);
              } else {
                nouveauReseau =
                    usineReseau.createSalleTp(nomReseau, adresseReseauTab, nombreMachine);
              }
            }

          } catch (JSONException e) {
            // Erreur de type (masque n'est pas un int, adresse n'est pas un tableau, etc.)
            lesErreurs.add(ErreurReseau.TYPE_CLE_INVALIDE);
          }
        }

        resultat.ajouterReseau(nouveauReseau);
        resultat.ajouterErreur(lesErreurs, nomReseau != null ? nomReseau : entryKey);
      } catch (JSONException e) {
        // Erreur de type ou de structure JSON pour ce réseau
        List<ErreurReseau> erreurJson = new ArrayList<>();
        erreurJson.add(ErreurReseau.SYNTAXE_JSON_INVALIDE);
        resultat.ajouterReseau(null);
        resultat.ajouterErreur(erreurJson, entryKey);
      }
    }

    return resultat;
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
