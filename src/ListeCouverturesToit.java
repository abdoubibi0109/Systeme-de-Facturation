
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * ListeDesCouverturesToit : Cette classe contient les données 
 * des différentes couvertures de toit disponibles.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 *
 */
public class ListeCouverturesToit {
   
   // Déclaration d'une constante de classes
   private static final String FIC_LISTE_COUVERTURES_TOIT = "listeCouverturesToit.csv";

   // Déclaration d'un attribut de classe (variable)
   private static CouvertureToit [] tableauCouverturesToit = new CouvertureToit[6];

   /**
    * Lire les données des différentes couvertures de toit dans le fichier 
    * listeCouverturesToit.csv. La première ligne dans ce fichier est la 
    * description des autres lignes et elle doit être ignorée pendant la 
    * lecture. Les autres lignes de ce fichier sont composées chacune de :
    *   - Identifiant de la couverture
    *   - Type de la couverture
    *   - Prix par pied carré
    *   - Durée de vie
    * 
    * Les données sont séparées entre elles par un point-virgule.
    */
   public static void lireFichierListeCouverturesToit() {
      try {
         BufferedReader lecteur = new BufferedReader(
            new FileReader(FIC_LISTE_COUVERTURES_TOIT));
         
         // Ignorer la première ligne (en-tête)
         String ligne = lecteur.readLine();
         
         int index = 0;
         // Lire les autres lignes
         while ((ligne = lecteur.readLine()) != null && index < 6) {
            // Découper la ligne selon le séparateur ";"
            String[] parties = ligne.split(";");
            
            if (parties.length >= 4) {
               int identifiant = Integer.parseInt(parties[0].trim());
               String typeCouverture = parties[1].trim();
               float prix = Float.parseFloat(parties[2].trim());
               String dureeVie = parties[3].trim();
               
               // Créer un objet CouvertureToit et l'ajouter au tableau
               tableauCouverturesToit[index] = new CouvertureToit(
                  identifiant, typeCouverture, prix, dureeVie);
               index++;
            }
         }
         
         lecteur.close();
         
      } catch (FileNotFoundException e) {
         System.out.println("Erreur : Fichier " + FIC_LISTE_COUVERTURES_TOIT + " non trouvé!");
      } catch (IOException e) {
         System.out.println("Erreur de lecture du fichier!");
      }
   }
   
   
   /**
    * Rechercher une couverture de toit donnée à partir de son identifiant.
    * Cette méthode doit parcourir le tableau des couvertures de toit 
    * tableauCouverturesToit pour trouver la couverture de toit dont 
    * l'identifiant correspond à l'identifiant passé en paramètre, ensuite
    * elle doit retourner cette couverture de toit.
    *
    * @param identifiant l'identifiant de la couverture
    * @return la couverture de toit si trouvée, sinon null
    *
    */
   public static CouvertureToit rechercherCouverture(int identifiant) {
      for (int i = 0; i < tableauCouverturesToit.length; i++) {
         if (tableauCouverturesToit[i] != null && 
             tableauCouverturesToit[i].getIdentifiant() == identifiant) {
            return tableauCouverturesToit[i];
         }
      }
      return null;
   }
   
   /**
    * Afficher les types de toit, les types de couverture, les prix et les durées de 
    * vie des différents types de couverture qui sont dans le tableau tableauCouverturesToit. 
    * Les données des différents types de couverture doivent être affichées selon le type de toit.
    */
   public static void afficher() {
      LocalDateTime maintenant = LocalDateTime.now();
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
      String dateFormatee = maintenant.format(formatter);
      
      System.out.println("\n  -------------------------------------------------------------------------------------");
      System.out.println("  " + Facture.NOM_ENTREPRISE);
      System.out.println("  Adresse :       " + Facture.ADRESSE_ENTREPRISE);
      System.out.println("  Téléphone :     " + Facture.TELEPHONE_ENTREPRISE);
      System.out.println("  Date et Heure : " + dateFormatee);
      System.out.println("  -------------------------------------------------------------------------------------\n");
      
      System.out.printf("  %-16s%-31s%-26s%-15s\n", 
                        Toit.LABEL_TYPE_TOIT, 
                        CouvertureToit.LABEL_TYPE_COUVERTURE,
                        CouvertureToit.LABEL_PRIX, 
                        CouvertureToit.LABEL_DUREE_VIE);
      System.out.println("  *************************************************************************************");
      
      // Afficher les couvertures pour toit plat (IDs 1, 2, 3)
      boolean premierToitPlat = true;
      for (int i = 0; i < tableauCouverturesToit.length; i++) {
         if (tableauCouverturesToit[i] != null) {
            int id = tableauCouverturesToit[i].getIdentifiant();
            if (id >= 1 && id <= 3) {
               if (premierToitPlat) {
                  System.out.printf("  %-16s%-31s%-26.2f%-15s\n",
                                    Toit.DESC_TOIT_PLAT,
                                    tableauCouverturesToit[i].getTypeCouverture(),
                                    tableauCouverturesToit[i].getPrixParPiedCarre(),
                                    tableauCouverturesToit[i].getDureeVie());
                  premierToitPlat = false;
               } else {
                  System.out.printf("  %-16s%-31s%-26.2f%-15s\n",
                                    "",
                                    tableauCouverturesToit[i].getTypeCouverture(),
                                    tableauCouverturesToit[i].getPrixParPiedCarre(),
                                    tableauCouverturesToit[i].getDureeVie());
               }
            }
         }
      }
      
      System.out.println();
      
      // Afficher les couvertures pour toit en pente (IDs 4, 5, 6)
      boolean premierToitPente = true;
      for (int i = 0; i < tableauCouverturesToit.length; i++) {
         if (tableauCouverturesToit[i] != null) {
            int id = tableauCouverturesToit[i].getIdentifiant();
            if (id >= 4 && id <= 6) {
               if (premierToitPente) {
                  System.out.printf("  %-16s%-31s%-26.2f%-15s\n",
                                    Toit.DESC_TOIT_EN_PENTE,
                                    tableauCouverturesToit[i].getTypeCouverture(),
                                    tableauCouverturesToit[i].getPrixParPiedCarre(),
                                    tableauCouverturesToit[i].getDureeVie());
                  premierToitPente = false;
               } else {
                  System.out.printf("  %-16s%-31s%-26.2f%-15s\n",
                                    "",
                                    tableauCouverturesToit[i].getTypeCouverture(),
                                    tableauCouverturesToit[i].getPrixParPiedCarre(),
                                    tableauCouverturesToit[i].getDureeVie());
               }
            }
         }
      }
      
      System.out.println("  -------------------------------------------------------------------------------------\n");
   }
}
