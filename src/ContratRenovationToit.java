/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * ContratRenovationToit : Cette classe représente un contrat
 * de rénovation de toit avec le client et le toit.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class ContratRenovationToit {
   
   // Attributs privés
   private Client client;
   private Toit toit;
   
   /**
    * Constructeur avec tous les attributs
    * 
    * @param client le client
    * @param toit le toit
    */
   public ContratRenovationToit(Client client, Toit toit) {
      this.client = client;
      this.toit = toit;
   }
   
   /**
    * Retourne le client
    * 
    * @return le client
    */
   public Client getClient() {
      return client;
   }
   
   /**
    * Retourne le toit
    * 
    * @return le toit
    */
   public Toit getToit() {
      return toit;
   }
}
