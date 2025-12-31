import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * Facture : Cette classe représente une facture pour
 * une rénovation de toit avec calculs de taxes.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 */
public class Facture {
   
   // Constantes pour les modes de paiement
   public static final char MODE_DEBIT = 'D';
   public static final char MODE_CREDIT = 'C';
   
   public static final String DESC_DEBIT = "Débit";
   public static final String DESC_CREDIT = "Crédit";
   
   // Constantes pour les taxes
   public static final float TAUX_TPS = 0.05f;
   public static final float TAUX_TVQ = 0.09975f;
   
   // Informations de l'entreprise
   public static final String NOM_ENTREPRISE = "Excellence Toiture Maison (ETM)";
   public static final String ADRESSE_ENTREPRISE = "700 rue Java, Zootopia, Québec Y0Z 6Y7";
   public static final String TELEPHONE_ENTREPRISE = "(514) 333-2121";
   
   // Format de date
   public static final DateTimeFormatter FORMAT_DATE = 
      DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
   
   public static final char SYMBOLE_DOLLAR = '$';
   
   // Attribut static pour le numéro de facture
   private static int numeroFacture = 0;
   
   // Attributs d'instance
   private int numeroFactureCourante;
   private char modePaiement;
   private float sousTotal;
   private float montantTPS;
   private float montantTVQ;
   private float montantTotal;
   private ContratRenovationToit contrat;
   
   /**
    * Constructeur avec mode de paiement et contrat
    * 
    * @param modePaiement le mode de paiement (D ou C)
    * @param contrat le contrat de rénovation
    */
   public Facture(char modePaiement, ContratRenovationToit contrat) {
      this.modePaiement = modePaiement;
      this.contrat = contrat;
      numeroFacture++;
      this.numeroFactureCourante = numeroFacture;
   }
   
   /**
    * Retourne le montant total
    * 
    * @return le montant total
    */
   public float getMontantTotal() {
      return montantTotal;
   }
   
   /**
    * Calcule le sous-total (surface * prix par pied carré)
    */
   public void calculerSousTotal() {
      float surface = contrat.getToit().getSurface();
      float prix = contrat.getToit().getCouverture().getPrixParPiedCarre();
      sousTotal = surface * prix;
   }
   
   /**
    * Calcule le montant TPS (5% du sous-total)
    */
   public void calculerMontantTPS() {
      montantTPS = sousTotal * TAUX_TPS;
   }
   
   /**
    * Calcule le montant TVQ (9.975% du sous-total)
    */
   public void calculerMontantTVQ() {
      montantTVQ = sousTotal * TAUX_TVQ;
   }
   
   /**
    * Calcule le montant total (sous-total + TPS + TVQ)
    */
   public void calculerMontantTotal() {
      montantTotal = sousTotal + montantTPS + montantTVQ;
   }
   
   /**
    * Retourne la description du mode de paiement
    * 
    * @return "Débit" si D, "Crédit" si C
    */
   public String getDescriptionModePaiement() {
      if (Character.toUpperCase(modePaiement) == MODE_DEBIT) {
         return DESC_DEBIT;
      } else if (Character.toUpperCase(modePaiement) == MODE_CREDIT) {
         return DESC_CREDIT;
      }
      return "";
   }
   
   /**
    * Affiche la facture formatée
    */
   public void afficher() {
      Client client = contrat.getClient();
      Toit toit = contrat.getToit();
      CouvertureToit couverture = toit.getCouverture();
      
      LocalDateTime maintenant = LocalDateTime.now();
      String dateFormatee = maintenant.format(FORMAT_DATE);
      
      System.out.println("\n  ---------------------------------------------------------");
      System.out.println("    " + NOM_ENTREPRISE);
      System.out.println("    Adresse :       " + ADRESSE_ENTREPRISE);
      System.out.println("    Téléphone :     " + TELEPHONE_ENTREPRISE);
      System.out.println("    Date et Heure : " + dateFormatee);
      System.out.println("    Facture No: " + numeroFactureCourante);
      System.out.println("  ---------------------------------------------------------\n");
      
      System.out.println("    Nom et prénom : " + client.getNom() + " " + client.getPrenom());
      System.out.println("    Téléphone : " + client.getNumeroTelephone());
      System.out.println("    Adresse du client : " + client.getAdresse() + "\n");
      
      System.out.println("    Le type de toit : " + toit.getDescriptionType());
      System.out.println("    Le type de couverture : " + couverture.getTypeCouverture());
      System.out.println("    La durée de vie : " + couverture.getDureeVie() + "\n");
      
      System.out.println("    La surface à couvrir : " + toit.getSurface() + " pied carré");
      System.out.println("    Le mode de paiement : " + getDescriptionModePaiement() + "\n");
      
      System.out.printf("    Prix par pied carré                   %.2f%c\n", 
                        couverture.getPrixParPiedCarre(), SYMBOLE_DOLLAR);
      System.out.printf("    Sous-total                            %.2f%c\n", 
                        sousTotal, SYMBOLE_DOLLAR);
      System.out.printf("    Montant TPS                           %.2f%c\n", 
                        montantTPS, SYMBOLE_DOLLAR);
      System.out.printf("    Montant TVQ                           %.2f%c\n", 
                        montantTVQ, SYMBOLE_DOLLAR);
      System.out.printf("    Montant total                         %.2f%c\n", 
                        montantTotal, SYMBOLE_DOLLAR);
      System.out.println("  ------------------------------------------------------");
      System.out.println("\t           Merci pour votre confiance!\n");
   }
}
