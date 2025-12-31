/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * Client : Cette classe représente un client avec ses informations
 * personnelles et sa carte de crédit (optionnelle).
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class Client {
   
   // Attributs privés
   private String prenom;
   private String nom;
   private String numeroTelephone;
   private String adresse;
   private CarteCredit carteCredit;
   
   /**
    * Constructeur avec tous les attributs
    * 
    * @param prenom le prénom du client
    * @param nom le nom du client
    * @param numeroTelephone le numéro de téléphone
    * @param adresse l'adresse du client
    * @param carteCredit la carte de crédit (peut être null si paiement débit)
    */
   public Client(String prenom, String nom, String numeroTelephone, 
                 String adresse, CarteCredit carteCredit) {
      this.prenom = prenom;
      this.nom = nom;
      this.numeroTelephone = numeroTelephone;
      this.adresse = adresse;
      this.carteCredit = carteCredit;
   }
   
   /**
    * Retourne le prénom du client
    * 
    * @return le prénom
    */
   public String getPrenom() {
      return prenom;
   }
   
   /**
    * Retourne le nom du client
    * 
    * @return le nom
    */
   public String getNom() {
      return nom;
   }
   
   /**
    * Retourne le numéro de téléphone
    * 
    * @return le numéro de téléphone
    */
   public String getNumeroTelephone() {
      return numeroTelephone;
   }
   
   /**
    * Retourne l'adresse du client
    * 
    * @return l'adresse
    */
   public String getAdresse() {
      return adresse;
   }
   
   /**
    * Retourne la carte de crédit
    * 
    * @return la carte de crédit (peut être null)
    */
   public CarteCredit getCarteCredit() {
      return carteCredit;
   }
}
