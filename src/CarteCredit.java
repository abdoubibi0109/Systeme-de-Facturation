import java.time.YearMonth;

/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * CarteCredit : Cette classe représente une carte de crédit
 * avec son type, numéro et date d'expiration.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class CarteCredit {
   
   // Constantes pour les types de carte
   public static final char TYPE_VISA = 'V';
   public static final char TYPE_MASTERCARD = 'M';
   
   public static final String DESC_VISA = "Visa";
   public static final String DESC_MASTERCARD = "MasterCard";
   
   // Attributs privés
   private String type;
   private String numero;
   private YearMonth dateExpiration;
   
   /**
    * Constructeur avec tous les attributs
    * 
    * @param type le type de la carte (V ou M)
    * @param numero le numéro de la carte
    * @param dateExpiration la date d'expiration
    */
   public CarteCredit(char type, String numero, YearMonth dateExpiration) {
      this.type = String.valueOf(type);
      this.numero = numero;
      this.dateExpiration = dateExpiration;
   }
   
   /**
    * Retourne le numéro de la carte
    * 
    * @return le numéro de la carte
    */
   public String getNumero() {
      return numero;
   }
   
   /**
    * Retourne la date d'expiration
    * 
    * @return la date d'expiration
    */
   public YearMonth getDateExpiration() {
      return dateExpiration;
   }
   
   /**
    * Retourne la description du type de carte
    * 
    * @return "Visa" si type est V, "MasterCard" si type est M
    */
   public String getDescriptionType() {
      if (type.charAt(0) == TYPE_VISA) {
         return DESC_VISA;
      } else if (type.charAt(0) == TYPE_MASTERCARD) {
         return DESC_MASTERCARD;
      }
      return "";
   }
}
