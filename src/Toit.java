/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * Toit : Cette classe représente un toit avec son type,
 * sa surface et sa couverture.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class Toit {
   
   // Constantes pour les types de toit
   public static final int ID_TOIT_PLAT = 1;
   public static final int ID_TOIT_EN_PENTE = 2;
   
   public static final String DESC_TOIT_PLAT = "Toit plat";
   public static final String DESC_TOIT_EN_PENTE = "Toit en pente";
   
   public static final String LABEL_TYPE_TOIT = "Type de toit";
   
   // Attributs privés
   private int identifiant;
   private float surface;
   private CouvertureToit couverture;
   
   /**
    * Constructeur avec tous les attributs
    * 
    * @param identifiant l'identifiant du type de toit
    * @param surface la surface à couvrir
    * @param couverture la couverture du toit
    */
   public Toit(int identifiant, float surface, CouvertureToit couverture) {
      this.identifiant = identifiant;
      this.surface = surface;
      this.couverture = couverture;
   }
   
   /**
    * Retourne la surface
    * 
    * @return la surface
    */
   public float getSurface() {
      return surface;
   }
   
   /**
    * Retourne la couverture
    * 
    * @return la couverture
    */
   public CouvertureToit getCouverture() {
      return couverture;
   }
   
   /**
    * Retourne la description du type de toit
    * 
    * @return "Toit plat" si identifiant=1, "Toit en pente" si identifiant=2
    */
   public String getDescriptionType() {
      if (identifiant == ID_TOIT_PLAT) {
         return DESC_TOIT_PLAT;
      } else if (identifiant == ID_TOIT_EN_PENTE) {
         return DESC_TOIT_EN_PENTE;
      }
      return "";
   }
}
