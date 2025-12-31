
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * ListeRenovations : Cette classe contient les nombres de rénovations 
 * faites et le montant total par type de couverture.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 *
 */
public class ListeRenovations {
   
   // Déclaration des constantes
   private static final String FIC_RENOVATIONS_FAITES = "lesRenovationsFaites.csv";
   
   // Déclaration d'un attribut de classe (variable)
   private static Renovation [] lesRenovationsFaites = new Renovation[6];
   
   /**
    * Rechercher une rénovation de toit faite à partir de son identifiant.
    * Cette méthode doit parcourir le tableau des rénovations de toit faites 
    * LesRenovationsFaites pour trouver la rénovation de toit faite dont 
    * l'identifiant correspond à l'identifiant passé en paramètre, ensuite
    * elle doit retourner cette rénovation de toit.
    *
    * @param ident l'identifiant de la rénovation recherchée
    * @return la rénovation de toit si trouvée, sinon null
    *
    */
   public static Renovation rechercherRenovation(int ident) {
      for (int i = 0; i < lesRenovationsFaites.length; i++) {
         if (lesRenovationsFaites[i] != null && 
             lesRenovationsFaites[i].getIdentifiantCouverture() == ident) {
            return lesRenovationsFaites[i];
         }
      }
      return null;
   }
   
  
   /**
    * Mettre à jour le nombre de rénovations et le montant total d'une rénovation 
    * de toit faite à partir de son identifiant. Cette méthode reçoit en paramètre
    * l'identifiant, le nombre de rénovations, et le montant d'une rénovation de 
    * toit faite. Elle fait appel à la méthode de recherche d'une rénovation de toit 
    * faite (voir la méthode rechercherRenovation) pour trouver la rénovation de toit
    * dont l'identifiant correspond à l'identifiant passé en paramètre. 
    * 
    * Si trouvée, elle met à jour le nombre de rénovations de toit et le montant total
    * de cette rénovation en ajoutant respectivement le nombre de rénovations passé en
    * paramètre au nombre de rénovations de la rénovation trouvée et le montant passé 
    * en paramètre au montant total de la rénovation trouvée. Sinon, une nouvelle 
    * rénovation de toit est créée avec tous les paramètres de la méthode, et elle doit
    * être ajoutée dans le tableau des rénovations de toit faites. La nouvelle rénovation de
    * toit créée doit être ajoutée dans la première colonne vide du tableau des rénovations
    * de toit faites.
    * 
    * @param identifiant l'identifiant de la rénovation de toit faite
    * @param nbRenovations le nombre de rénovations faites
    * @param montant le montant de la rénovation faite
    */
   public static void mettreAJourRenovation(int identifiant, int nbRenovations, 
         float montant) {
      
      // Rechercher si la rénovation existe déjà
      Renovation reno = rechercherRenovation(identifiant);
      
      if (reno != null) {
         // Mise à jour d'une rénovation existante
         reno.setNombreRenovations(reno.getNombreRenovations() + nbRenovations);
         reno.setMontantTotal(reno.getMontantTotal() + montant);
      } else {
         // Créer une nouvelle rénovation et l'ajouter au tableau
         Renovation nouvelleReno = new Renovation(identifiant, nbRenovations, montant);
         
         // Trouver la première position vide
         for (int i = 0; i < lesRenovationsFaites.length; i++) {
            if (lesRenovationsFaites[i] == null) {
               lesRenovationsFaites[i] = nouvelleReno;
               break;
            }
         }
      }
   }
   
   /**
    * Afficher les types de toit, les types de couverture, le nombre de rénovations faites 
    * et le montant total par type de couverture des différents rénovations de toit faites. 
    * Voir la trace d'exécution fournie avec l'énoncé du travail pratique 3 pour plus de 
    * détails.
    */
   public static void afficher() {
      LocalDateTime maintenant = LocalDateTime.now();
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
      String dateFormatee = maintenant.format(formatter);
      
      System.out.println("\n  -----------------------------------------------------------------------------------------");
      System.out.println("  " + Facture.NOM_ENTREPRISE);
      System.out.println("  Adresse :       " + Facture.ADRESSE_ENTREPRISE);
      System.out.println("  Téléphone :     " + Facture.TELEPHONE_ENTREPRISE);
      System.out.println("  Date et Heure : " + dateFormatee);
      System.out.println("  -----------------------------------------------------------------------------------------\n");
      
      System.out.printf("  %-16s%-31s%-26s%-15s\n", 
                        Toit.LABEL_TYPE_TOIT, 
                        CouvertureToit.LABEL_TYPE_COUVERTURE,
                        "Nombre de rénovations", 
                        "Montant de vente");
      System.out.println("  *****************************************************************************************");
      
      // Afficher les rénovations pour toit plat (IDs 1, 2, 3)
      boolean premierToitPlat = true;
      for (int id = 1; id <= 3; id++) {
         CouvertureToit couv = ListeCouverturesToit.rechercherCouverture(id);
         if (couv != null) {
            Renovation reno = rechercherRenovation(id);
            int nbReno = (reno != null) ? reno.getNombreRenovations() : 0;
            float montant = (reno != null) ? reno.getMontantTotal() : 0.0f;
            
            if (premierToitPlat) {
               System.out.printf("  %-16s%-31s%-26d%-15.2f\n",
                                 Toit.DESC_TOIT_PLAT,
                                 couv.getTypeCouverture(),
                                 nbReno,
                                 montant);
               premierToitPlat = false;
            } else {
               System.out.printf("  %-16s%-31s%-26d%-15.2f\n",
                                 "",
                                 couv.getTypeCouverture(),
                                 nbReno,
                                 montant);
            }
         }
      }
      
      System.out.println();
      
      // Afficher les rénovations pour toit en pente (IDs 4, 5, 6)
      boolean premierToitPente = true;
      for (int id = 4; id <= 6; id++) {
         CouvertureToit couv = ListeCouverturesToit.rechercherCouverture(id);
         if (couv != null) {
            Renovation reno = rechercherRenovation(id);
            int nbReno = (reno != null) ? reno.getNombreRenovations() : 0;
            float montant = (reno != null) ? reno.getMontantTotal() : 0.0f;
            
            if (premierToitPente) {
               System.out.printf("  %-16s%-31s%-26d%-15.2f\n",
                                 Toit.DESC_TOIT_EN_PENTE,
                                 couv.getTypeCouverture(),
                                 nbReno,
                                 montant);
               premierToitPente = false;
            } else {
               System.out.printf("  %-16s%-31s%-26d%-15.2f\n",
                                 "",
                                 couv.getTypeCouverture(),
                                 nbReno,
                                 montant);
            }
         }
      }
      
      System.out.println("  -----------------------------------------------------------------------------------------\n");
   }

   /**
    * Écrire les types de toit, les types de couverture, le nombre de rénovations faites 
    * et le montant total par type de couverture des différents rénovations de toit faites
    * dans le fichier lesRenovationsFaites.csv. Les données à écrire sont dans le tableau 
    * lesRenovationsFaites. Pour plus de détails, voir le fichier lesRenovationsFaites.csv
    * fourni avec l'énoncé du travail pratique 3.
    */
   public static void ecrire() {
      try {
         PrintWriter writer = new PrintWriter(FIC_RENOVATIONS_FAITES);
         
         // Écrire l'en-tête
         writer.println("Type de toit;Type de couverture;Nombre de rénovations;Montant de vente");
         
         // Écrire les données pour toit plat (IDs 1, 2, 3)
         boolean premierToitPlat = true;
         for (int id = 1; id <= 3; id++) {
            CouvertureToit couv = ListeCouverturesToit.rechercherCouverture(id);
            if (couv != null) {
               Renovation reno = rechercherRenovation(id);
               int nbReno = (reno != null) ? reno.getNombreRenovations() : 0;
               float montant = (reno != null) ? reno.getMontantTotal() : 0.0f;
               
               if (premierToitPlat) {
                  writer.println(Toit.DESC_TOIT_PLAT + ";" + 
                                couv.getTypeCouverture() + ";" + 
                                nbReno + ";" + montant);
                  premierToitPlat = false;
               } else {
                  writer.println(";" + 
                                couv.getTypeCouverture() + ";" + 
                                nbReno + ";" + montant);
               }
            }
         }
         
         // Écrire les données pour toit en pente (IDs 4, 5, 6)
         boolean premierToitPente = true;
         for (int id = 4; id <= 6; id++) {
            CouvertureToit couv = ListeCouverturesToit.rechercherCouverture(id);
            if (couv != null) {
               Renovation reno = rechercherRenovation(id);
               int nbReno = (reno != null) ? reno.getNombreRenovations() : 0;
               float montant = (reno != null) ? reno.getMontantTotal() : 0.0f;
               
               if (premierToitPente) {
                  writer.println(Toit.DESC_TOIT_EN_PENTE + ";" + 
                                couv.getTypeCouverture() + ";" + 
                                nbReno + ";" + montant);
                  premierToitPente = false;
               } else {
                  writer.println(";" + 
                                couv.getTypeCouverture() + ";" + 
                                nbReno + ";" + montant);
               }
            }
         }
         
         writer.close();
         
      } catch (IOException e) {
         System.out.println("Erreur lors de l'écriture du fichier!");
      }
   }
}
