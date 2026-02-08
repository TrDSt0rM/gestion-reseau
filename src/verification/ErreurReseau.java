package verification;

/**
 * Enumération des différents cas d'erreur lors de la vérification d'un réseau.
 *
 * @author alex.plociennik
 */
public enum ErreurReseau {
  // Pas d'erreur
  AUCUNE_ERREUR("ERR_000", "Aucune erreur détectée"),
  
  // Erreurs liées au réseau
  NOM_RESEAU_INVALIDE("ERR_001", "le nom du réseau est invalide"),

  // Erreurs liées à l'adresse IP
  ADRESSE_TAILLE_INVALIDE("ERR_002", "L'adresse IP ne contient pas 4 octets"), 
  OCTET_HORS_LIMITE("ERR_003", "Un octet de l'adresse est hors de la plage [0-255]"), 
  ADRESSE_DEJA_UTILISEE("ERR_04", "L'adresse réseau est déjà utilisée par un autre réseau"),

  // Erreurs liées au masque
  MASQUE_INVALIDE("ERR_005", "Le masque doit être 16, 24 ou 25"),
  TROP_APPAREIL("ERR_006", "Le réseau possède trop d'appareil pour ce masque"),

  // Erreurs liées aux composants du réseau
  AUCUN_SWITCH("ERR_007", "Le réseau ne contient aucun switch"), 
  AUCUNE_MACHINE("ERR_008", "Le réseau ne contient aucune machine"),

  // Erreurs liées aux collections de réseaux
  ADRESSES_RESEAU_DUPLIQUEES("ERR_009", "Plusieurs réseaux ont la même adresse"),

  // Erreurs liées au JSON
  FICHIER_INDISPONIBLE("ERR_010", "Chemin d'accès du fichier doit être incorrecte."), 
  SYNTAXE_JSON_INVALIDE("ERR_011", "Le fichier JSON est invalide (syntaxe"),
  AUCUNE_CLE_NOM("ERR_012", "Le reseau ne possède pas de clé pour le nom"),
  AUCUNE_CLE_ADRESSE("ERR_013", "Le reseau ne possède pas de clé pour l'adresse IP"),
  AUCUNE_CLE_MASQUE("ERR_014", "Le reseau ne possède pas de clé pour le masque"),
  AUCUNE_CLE_MACHINE("ERR_015", "Le reseau ne possède pas de clé pour les machines"),
  TYPE_ADRESSE_INVALIDE("ERR_016", "L'adresse du réseau doit être un tableau d'entier"),
  TYPE_CLE_INVALIDE("ERR_017", "Le type d'une des clés n'est pas le bon !");

  private final String code;
  private final String description;

  ErreurReseau(String code, String description) {
    this.code = code;
    this.description = description;
  }

  public String getCode() {
    return code;
  }

  public String getDescription() {
    return description;
  }

  /**
   * Vérifie si c'est une erreur (différent de AUCUNE_ERREUR).
   *
   * @return true s'il y a une erreur, false sinon
   */
  public boolean estErreur() {
    return this != AUCUNE_ERREUR;
  }

  @Override
  public String toString() {
    return code + ": " + description;
  }
}
