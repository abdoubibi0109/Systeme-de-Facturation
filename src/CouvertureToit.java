/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * CouvertureToit : Cette classe représente un type de couverture
 * de toit avec son identifiant, type, prix et durée de vie.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class CouvertureToit {
   
   // Constantes pour les identifiants des types de couverture
   public static final int ID_MEMBRANE_ELASTOMERE = 1;
   public static final int ID_MEMBRANE_TPO = 2;
   public static final int ID_MEMBRANE_EPDM = 3;
   public static final int ID_BARDEAUX_ASPHALTE = 4;
   public static final int ID_METAL = 5;
   public static final int ID_ARDOISE = 6;
   
   // Constantes pour l'affichage
   public static final String LABEL_TYPE_COUVERTURE = "Type de couverture";
   public static final String LABEL_PRIX = "Prix par pied carré ($)";
   public static final String LABEL_DUREE_VIE = "Durée de vie";
   
   // Attributs privés
   private int identifiant;
   private String typeCouverture;
   private float prixParPiedCarre;
   private String dureeVie;
   
   /**
    * Constructeur avec tous les attributs
    * 
    * @param identifiant l'identifiant du type de couverture
    * @param typeCouverture le type de couverture
    * @param prixParPiedCarre le prix par pied carré
    * @param dureeVie la durée de vie
    */
   public CouvertureToit(int identifiant, String typeCouverture, 
                         float prixParPiedCarre, String dureeVie) {
      this.identifiant = identifiant;
      this.typeCouverture = typeCouverture;
      this.prixParPiedCarre = prixParPiedCarre;
      this.dureeVie = dureeVie;
   }
   
   /**
    * Retourne l'identifiant
    * 
    * @return l'identifiant
    */
   public int getIdentifiant() {
      return identifiant;
   }
   
   /**
    * Retourne le type de couverture
    * 
    * @return le type de couverture
    */
   public String getTypeCouverture() {
      return typeCouverture;
   }
   
   /**
    * Retourne le prix par pied carré
    * 
    * @return le prix par pied carré
    */
   public float getPrixParPiedCarre() {
      return prixParPiedCarre;
   }
   
   /**
    * Retourne la durée de vie
    * 
    * @return la durée de vie
    */
   public String getDureeVie() {
      return dureeVie;
   }
}
