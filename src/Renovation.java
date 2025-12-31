/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * Renovation : Cette classe représente les rénovations faites
 * pour un type de couverture donné.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class Renovation {
   
   // Attributs privés
   private int identifiantCouverture;
   private int nombreRenovations;
   private float montantTotal;
   
   /**
    * Constructeur avec tous les attributs
    * 
    * @param identifiantCouverture l'identifiant du type de couverture
    * @param nombreRenovations le nombre de rénovations
    * @param montantTotal le montant total des rénovations
    */
   public Renovation(int identifiantCouverture, int nombreRenovations, 
                     float montantTotal) {
      this.identifiantCouverture = identifiantCouverture;
      this.nombreRenovations = nombreRenovations;
      this.montantTotal = montantTotal;
   }
   
   /**
    * Modifie le nombre de rénovations
    * 
    * @param nombreRenovations le nouveau nombre de rénovations
    */
   public void setNombreRenovations(int nombreRenovations) {
      this.nombreRenovations = nombreRenovations;
   }
   
   /**
    * Modifie le montant total
    * 
    * @param montantTotal le nouveau montant total
    */
   public void setMontantTotal(float montantTotal) {
      this.montantTotal = montantTotal;
   }
   
   /**
    * Retourne l'identifiant de la couverture
    * 
    * @return l'identifiant
    */
   public int getIdentifiantCouverture() {
      return identifiantCouverture;
   }
   
   /**
    * Retourne le nombre de rénovations
    * 
    * @return le nombre de rénovations
    */
   public int getNombreRenovations() {
      return nombreRenovations;
   }
   
   /**
    * Retourne le montant total
    * 
    * @return le montant total
    */
   public float getMontantTotal() {
      return montantTotal;
   }
}
