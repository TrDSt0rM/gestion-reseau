package verification;

import constructeur.UsineReseau;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import metier.Machine;
import metier.Reseau;
import metier.Switch;

/**
 * Classe qui permet les vérifications des erreurs sur un réseau ou une liste de réseau.
 *
 * @author alex.plociennik
 */
public class VerifierReseau {

  /**
   * nombre d'octet que contient une adresse IP V4.
   */
  private final int tailleAdresseIpV4 = 4;

  /**
   * La liste des masques autorisés.
   */
  private final List<Integer> mesMasques = List.of(16, 24, 25);

  /**
   * La liste des nombres maximum d'appareils autorisés sur un réseau en fonction des masques.
   */
  private final List<Integer> nombreAppareilsMax = List.of(65536, 256, 128);

  private final UsineReseau monUsineReseau = new UsineReseau();

  public int getTailleAdresseIpV4() {
    return tailleAdresseIpV4;
  }

  public List<Integer> getMesMasques() {
    return mesMasques;
  }

  public List<Integer> getNombreAppareilsMax() {
    return nombreAppareilsMax;
  }

  /**
   * Constructeur de la classe VerifierReseau.
   */
  public VerifierReseau() {
    super();
  }

  /**
   * Vérifie si un réseau ne possède pas d'erreur.
   *
   * @param monReseau le réseau à vérifier
   * @return renvoie une liste d'erreur contenant toutes les erreurs soulevées lors de la
   *         vérification. Les erreurs possible sont une erreur de masque (différents des masques
   *         prédéfinis), une erreur si le réseau n'a aucun switch ou machine et une erreur si
   *         l'adresseIP v4 est mal structurée. Sinon AUCUNE_ERREUR est renvoyer.
   */
  public List<ErreurReseau> verificationReseau(Reseau monReseau) {
    List<ErreurReseau> mesErreursReseau = new ArrayList<ErreurReseau>();

    // Vérifie si le nom du réseau est valide
    ErreurReseau reponseNom = nomReseauValide(monReseau.getNom());
    if (!reponseNom.equals(ErreurReseau.AUCUNE_ERREUR)) {
      mesErreursReseau.add(reponseNom);
    }

    // Vérifie si le masque est bien construit
    ErreurReseau reponseMasque = verifierMasque(monReseau.getMasqueSousReseau());
    if (!reponseMasque.equals(ErreurReseau.AUCUNE_ERREUR)) { // il y a eu une erreur
      mesErreursReseau.add(reponseMasque);
    } else {
      // vérifie que l'on a pas trop de machine sur le réseau en focntion du masque
      int nombreAppareil = monReseau.getLesMachines().size() + monReseau.getLesSwitchs().size();
      ErreurReseau reponseNomBreAppareilReseau =
          nombreAppareilReseauValide(nombreAppareil, monReseau.getMasqueSousReseau());
      if (!reponseNomBreAppareilReseau.equals(ErreurReseau.AUCUNE_ERREUR)) {
        mesErreursReseau.add(reponseNomBreAppareilReseau);
      }
    }

    // vérifie si le réseau possède au moins un switch
    ErreurReseau reponseSwitch = switchsExistant(monReseau.getLesSwitchs());
    if (!reponseSwitch.equals(ErreurReseau.AUCUNE_ERREUR)) {
      mesErreursReseau.add(reponseSwitch);
    }

    // vérifie si le réseau possède au moins une machine
    ErreurReseau reponseMachine = machinesExistant(monReseau.getLesMachines());
    if (!reponseMachine.equals(ErreurReseau.AUCUNE_ERREUR)) {
      mesErreursReseau.add(reponseMachine);
    }



    // vérifie si la taille de l'adresseIP est bien une IPv4
    ErreurReseau reponseTailleAdresse = tailleAdresseValide(monReseau.getAdresseOctet().length);
    if (!reponseTailleAdresse.equals(ErreurReseau.AUCUNE_ERREUR)) {
      mesErreursReseau.add(reponseTailleAdresse);
    } else {
      // vérifie que l'adresseIP est bien composé que d'octet
      ErreurReseau reponseOctetAdresse = octetAdresseIpV4Vaide(monReseau.getAdresseOctet());
      if (!reponseOctetAdresse.equals(ErreurReseau.AUCUNE_ERREUR)) {
        mesErreursReseau.add(reponseOctetAdresse);
      }
    }

    // Aucune erreur détecter alors on renvoit aucune erreur.
    if (mesErreursReseau.isEmpty()) {
      mesErreursReseau.add(ErreurReseau.AUCUNE_ERREUR);
    }
    return mesErreursReseau;
  }

  /**
   * Vérifie si une collection de réseau est correcte.
   *
   * @param lesReseauxNonVerifies les réseaux créés à vérifier
   * @param lesReseauxExistants les réseaux déjà créés et vérifiés
   * @return renvoie une liste de liste d'erreur contenant toutes les erreurs soulevées lors de la
   *         vérification de chaque réseaux. Les erreurs possible sont une erreur de masque
   *         (différents des masques prédéfinis), une erreur si le réseau n'a aucun switch ou
   *         machine, une erreur si l'adresseIP v4 est mal structurée (mauvais taille ou octet) et
   *         une erreur si l'adresseIP est déjà utilisée par un autre réseau. Sinon AUCUNE_ERREUR
   *         est renvoyer pour ce réseau.
   */
  public List<List<ErreurReseau>> verificationReseau(List<Reseau> lesReseauxNonVerifies,
      List<Reseau> lesReseauxExistants) {
    // liste final qui contient toutes les listes d'erreur de chaque réseau
    List<List<ErreurReseau>> maListeErreursReseau = new ArrayList<List<ErreurReseau>>();
    // créé une copie de la liste afin de pouvoir ajouter les nouveaux réseaux vérifiés.
    List<Reseau> tousLesResauxExistantsList = new ArrayList<Reseau>();
    tousLesResauxExistantsList.addAll(lesReseauxExistants);

    // vérifie que chaque réseau est valide
    for (Reseau reseau : lesReseauxNonVerifies) {
      List<ErreurReseau> mesErreursReseau = new ArrayList<ErreurReseau>();
      mesErreursReseau = verificationReseau(reseau);

      // si aucune erreur n'a été détecté
      if (mesErreursReseau.contains(ErreurReseau.AUCUNE_ERREUR)) {
        // si l'adresse est valide, on vérifie si elle est disponible
        if ((!mesErreursReseau.contains(ErreurReseau.ADRESSE_TAILLE_INVALIDE))
            && (!mesErreursReseau.contains(ErreurReseau.OCTET_HORS_LIMITE))) {
          ErreurReseau reponseAdresseDisponible =
              adresseReseauDisponible(reseau.getAdresseOctet(), tousLesResauxExistantsList);
          // si l'adresse est déjà prise alors on enleve aucune erreur et on ajoute l'erreur
          // obtenue, sinon on ajoute le réseau à la liste des réseaux créés.
          if (!reponseAdresseDisponible.equals(ErreurReseau.AUCUNE_ERREUR)) {
            mesErreursReseau.remove(ErreurReseau.AUCUNE_ERREUR);
            mesErreursReseau.add(reponseAdresseDisponible);
          } else {
            tousLesResauxExistantsList.add(reseau);
          }
        }
      }

      // ajout de ma liste d'erreur d'un réseau à ma liste de toutes les listes d'erreurs des
      // réseaux.
      maListeErreursReseau.add(mesErreursReseau);
    }
    return maListeErreursReseau;
  }

  /**
   * Vérifie la disponibilité d'une adresseIP d'un réseau.
   *
   * @param adresseReseau l'adresse à vérifier
   * @param mesReseaux la liste de tous les réseaux déjà créés
   * @return une ErreurReseau de type ADRESSE_DEJA_UTILISEE si l'adresse n'est pas disponible sinon
   *         renvoie AUCUNE_ERREUR
   */
  private ErreurReseau adresseReseauDisponible(Integer[] adresseReseau, List<Reseau> mesReseaux) {
    for (Reseau r : mesReseaux) {
      Integer[] adresseOctet = r.getAdresseOctet();
      if (adresseOctet[0].equals(adresseReseau[0]) && adresseOctet[1].equals(adresseReseau[1])
          && adresseOctet[2].equals(adresseReseau[2])) {
        return ErreurReseau.ADRESSE_DEJA_UTILISEE;
      }
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si la réseau possède au moins une machine.
   *
   * @param lesMachines les machines du réseau
   * @return une ErreurReseau de type AUCUNE_MACHINE si le réseau ne possède pas de machines, sinon
   *         renvoie AUCUNE_ERREUR
   */
  private ErreurReseau machinesExistant(Set<Machine> lesMachines) {
    if (lesMachines.isEmpty()) {
      return ErreurReseau.AUCUNE_MACHINE;
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si le nom du réseau est valide.
   *
   * @param nom le nom du réseau
   * @return une ErreurReseau de type NOM_RESEAU_INVALIDE si le réseau possède un nom vide ou juste
   *         un espace, sinon renvoie AUCUNE_ERREUR
   */
  private ErreurReseau nomReseauValide(String nom) {
    if (nom.equals("") || nom.equals(" ")) {
      return ErreurReseau.NOM_RESEAU_INVALIDE;
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie que le réseau ne possède pas trop d'appareil en fonction du masque.
   *
   * @param nombreAppareil le nombre d'appareil sur le réseau
   * @param masqueSousReseau le masque du réseau au format CIDR
   * @return une ErreurReseau de type TROP_APPAREIL si le réseau possède trop d'appareil par rapport
   *         au masque, sinon renvoie AUCUNE_ERREUR
   */
  private ErreurReseau nombreAppareilReseauValide(int nombreAppareil, Integer masqueSousReseau) {
    int numeroIpPremierAppareil = monUsineReseau.getIpPremierAppareil();
    int numeroIpDernierAppareil = numeroIpPremierAppareil + nombreAppareil - 1;
    for (int i = 0; i < this.mesMasques.size(); i++) {
      if (this.mesMasques.get(i) == masqueSousReseau) {
        if (numeroIpDernierAppareil > nombreAppareilsMax.get(i)) {
          return ErreurReseau.TROP_APPAREIL;
        }
      }
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si l'adresseIP v4 du réseau possède bien que des octets (soit compris sur l'intervalle
   * [0-255]).
   *
   * @param adresseReseau l'adresseIP v4 du réseau
   * @return une ErreurReseau de type OCTET_HORS_LIMITE si l'un des octets de l'adresseIP v4 n'est
   *         pas dans le bon intervalle, sinon renvoie AUCUNE_ERREUR
   */
  private ErreurReseau octetAdresseIpV4Vaide(Integer[] adresseReseau) {
    for (int i = 0; i < tailleAdresseIpV4; i++) {
      if (adresseReseau[i] < 0 || adresseReseau[i] > 255) {
        return ErreurReseau.OCTET_HORS_LIMITE;
      }
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si le réseau possède au moins un switch.
   *
   * @param lesSwitchs les switchs du réseau
   * @return une ErreurReseau de type AUCUN_SWITCH si le réseau ne possède pas de switchs, sinon
   *         renvoie AUCUNE_ERREUR
   */
  private ErreurReseau switchsExistant(List<Switch> lesSwitchs) {
    if (lesSwitchs.isEmpty()) {
      return ErreurReseau.AUCUN_SWITCH;
    }
    return ErreurReseau.AUCUNE_ERREUR;
  }

  /**
   * Vérifie si l'adresseIP v4 du réseau possède bien 4 octet.
   *
   * @param length la taille de l'adresseIP
   * @return une ErreurReseau de type ADRESSE_TAILLE_INVALIDE si l'adresse ne possède pas la bonne
   *         taille, sinon renvoie AUCUNE_ERREUR
   */
  private ErreurReseau tailleAdresseValide(int length) {
    if (length != tailleAdresseIpV4) {
      return ErreurReseau.ADRESSE_TAILLE_INVALIDE;
    } else {
      return ErreurReseau.AUCUNE_ERREUR;
    }
  }

  /**
   * Vérifie si le masque entré correspond aux masques autorisés.
   *
   * @param monMasque le masque à vérifier
   * @return une ErreurReseau de type MASQUE_INVALIDE si le masque ne correspond pas aux masques
   *         autorisés, sinon renvoie AUCUNE_ERREUR
   */
  private ErreurReseau verifierMasque(int monMasque) {
    for (int masque : mesMasques) {
      if (masque == monMasque) {
        return ErreurReseau.AUCUNE_ERREUR;
      }
    }
    return ErreurReseau.MASQUE_INVALIDE;
  }

}
