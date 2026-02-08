package verification;

/**
 * Enumération des différents cas d'erreur lors de la vérification d'un réseau.
 * 
 * @author alex.plociennik
 */
public enum ErreurReseau {
  // Pas d'erreur
  AUCUNE_ERREUR("ERR_000", "Aucune erreur détectée"),

  // Erreurs liées à l'adresse IP
  ADRESSE_TAILLE_INVALIDE("ERR_001", "L'adresse IP ne contient pas 4 octets"), OCTET_HORS_LIMITE(
      "ERR_002", "Un octet de l'adresse est hors de la plage [0-255]"), ADRESSE_DEJA_UTILISEE(
          "ERR_003", "L'adresse réseau est déjà utilisée par un autre réseau"),

  // Erreurs liées au masque
  MASQUE_INVALIDE("ERR_004", "Le masque doit être 16, 24 ou 25"),

  // Erreurs liées aux composants du réseau
  AUCUN_SWITCH("ERR_005", "Le réseau ne contient aucun switch"), AUCUNE_MACHINE("ERR_006",
      "Le réseau ne contient aucune machine"),

  // Erreurs liées aux collections de réseaux
  ADRESSES_RESEAU_DUPLIQUEES("ERR_007", "Plusieurs réseaux ont la même adresse"),
  FICHIER_INDISPONIBLE("ERR_008", "Chemin d'accès du fichier doit être incorrecte.");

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
