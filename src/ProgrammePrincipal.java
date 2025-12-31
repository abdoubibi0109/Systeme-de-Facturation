import java.time.YearMonth;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Université du Québec à Montréal (UQAM)
 * INF1120 - 010 - Automne 2025
 * Travail pratique 3
 * 
 * Classe ProgrammePrincipal contient les méthodes d'affichage de menus, de 
 * saisies et de validations. Également, elle contient la méthode "main". 
 * 
 * Cette classe permet de tester toutes les autres classes en créant des objets 
 * et en appelant leurs méthodes lors de l'application des règles d'affaires 
 * liées aux différentes options du menu principal.
 * 
 * @author Moustapha Gueye
 * @codePeramnent GUEM05299801
 * @since 17 Novembre 2025
 *
 */
public class ProgrammePrincipal {

   // Constantes pour la validation du menu
   private static final int CHOIX_MIN = 1;
   private static final int CHOIX_MAX = 4;
   
   // Constantes pour la validation des informations du client
   private static final int LONGUEUR_MIN_NOM = 2;
   private static final int LONGUEUR_MAX_NOM = 25;
   private static final int LONGUEUR_MIN_PRENOM = 2;
   private static final int LONGUEUR_MAX_PRENOM = 25;
   private static final int LONGUEUR_MIN_ADRESSE = 10;
   private static final int LONGUEUR_MAX_ADRESSE = 80;
   
   // Constantes pour la validation de la carte de crédit
   private static final int MOIS_MIN = 1;
   private static final int MOIS_MAX = 12;
   private static final int ANNEE_MIN = 2025;
   private static final int ANNEE_MAX = 2050;
   
   private static Scanner clavier = new Scanner(System.in);
   
   /**
    * Affiche le message de bienvenue
    */
   public static void afficherMessageBienvenue() {
      System.out.println("\n ----------------------------------------------------------------------------");
      System.out.println(" Bienvenue dans le système de facturation de Excellence Toiture Maison (ETM)");
      System.out.println(" ----------------------------------------------------------------------------\n");
   }
   
   /**
    * Affiche le menu principal et saisit le choix de l'utilisateur avec validation
    * Inclut la gestion des exceptions pour les saisies invalides
    * 
    * @return le choix validé de l'utilisateur
    */
   public static int saisirEtValiderChoixMenu() {
      int choix = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.println("\n  *** Menu de choix ***");
         System.out.println("  1. Afficher les types de toit, les types de couvertures, les prix et les durées de vie");
         System.out.println("  2. Facturer la rénovation d'une toiture");
         System.out.println("  3. Afficher le nombre de rénovations faites et le montant total par type de couverture");
         System.out.println("  4. Quitter le programme\n");
         System.out.print("\n  Entrez votre choix : ");
         
         try {
            choix = clavier.nextInt();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (choix >= CHOIX_MIN && choix <= CHOIX_MAX) {
               valide = true;
            } else {
               System.out.println("\n  L'option choisie est invalide!");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  L'option choisie est invalide!");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return choix;
   }
   
   /**
    * Saisit et valide le prénom du client
    * 
    * @return le prénom validé
    */
   public static String saisirEtValiderPrenom() {
      String prenom = "";
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le prénom du client (entre " + LONGUEUR_MIN_PRENOM + 
                         " et " + LONGUEUR_MAX_PRENOM + " caractères inclusivement): ");
         prenom = clavier.nextLine();
         
         if (prenom.length() >= LONGUEUR_MIN_PRENOM && 
             prenom.length() <= LONGUEUR_MAX_PRENOM) {
            valide = true;
         } else {
            System.out.println("\n  Le prénom est invalide!");
         }
      }
      
      return prenom;
   }
   
   /**
    * Saisit et valide le nom du client
    * 
    * @return le nom validé
    */
   public static String saisirEtValiderNom() {
      String nom = "";
      boolean valide = false;
      
      while (!valide) {
         System.out.print("\n  Entrez le nom du client (entre " + LONGUEUR_MIN_NOM + 
                         " et " + LONGUEUR_MAX_NOM + " caractères inclusivement): ");
         nom = clavier.nextLine();
         
         if (nom.length() >= LONGUEUR_MIN_NOM && 
             nom.length() <= LONGUEUR_MAX_NOM) {
            valide = true;
         } else {
            System.out.println("\n  Le nom est invalide!\n");
         }
      }
      
      return nom;
   }
   
   /**
    * Saisit et valide le numéro de téléphone du client
    * Format attendu : (XXX) XXX-XXXX
    * 
    * @return le numéro de téléphone validé
    */
   public static String saisirEtValiderNumeroTelephone() {
      String numero = "";
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le numéro de téléphone du client (Exemple : (514) 399-6116): ");
         numero = clavier.nextLine();
         
         // Validation du format : (XXX) XXX-XXXX
         if (numero.matches("\\(\\d{3}\\) \\d{3}-\\d{4}")) {
            valide = true;
         } else {
            System.out.println("\n  Le numéro de téléphone est invalide!\n");
         }
      }
      
      return numero;
   }
   
   /**
    * Saisit et valide l'adresse du client
    * 
    * @return l'adresse validée
    */
   public static String saisirEtValiderAdresse() {
      String adresse = "";
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez l'adresse du client (entre " + LONGUEUR_MIN_ADRESSE + 
                         " et " + LONGUEUR_MAX_ADRESSE + " caractères inclusivement): ");
         adresse = clavier.nextLine();
         
         if (adresse.length() >= LONGUEUR_MIN_ADRESSE && 
             adresse.length() <= LONGUEUR_MAX_ADRESSE) {
            valide = true;
         } else {
            System.out.println("\n  L'adresse du client est invalide!\n");
         }
      }
      
      return adresse;
   }
   
   /**
    * Saisit et valide l'identifiant du type de toit
    * Inclut la gestion des exceptions
    * 
    * @return l'identifiant validé (1 ou 2)
    */
   public static int saisirEtValiderIdentifiantTypeToit() {
      int identifiant = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le type de toit (1 pour le toit plat, ou 2 pour le toit en pente) : ");
         
         try {
            identifiant = clavier.nextInt();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (identifiant == Toit.ID_TOIT_PLAT || identifiant == Toit.ID_TOIT_EN_PENTE) {
               valide = true;
            } else {
               System.out.println("\n  L'identifiant du type de toit est invalide!\n");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  L'identifiant du type de toit est invalide!\n");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return identifiant;
   }
   
   /**
    * Saisit et valide l'identifiant du type de couverture pour toit plat
    * Inclut la gestion des exceptions
    * 
    * @return l'identifiant validé (1, 2 ou 3)
    */
   public static int saisirEtValiderCouvertureToitPlat() {
      int identifiant = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le type de couverture (1 Membrane élastomère,\n" +
                         "    2 pour Membrane TPO, ou 3 pour Membrane EPDM) : ");
         
         try {
            identifiant = clavier.nextInt();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (identifiant >= 1 && identifiant <= 3) {
               valide = true;
            } else {
               System.out.println("\n  L'identifiant du type de couverture est invalide!\n");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  L'identifiant du type de couverture est invalide!\n");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return identifiant;
   }
   
   /**
    * Saisit et valide l'identifiant du type de couverture pour toit en pente
    * Inclut la gestion des exceptions
    * 
    * @return l'identifiant validé (4, 5 ou 6)
    */
   public static int saisirEtValiderCouvertureToitEnPente() {
      int identifiant = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le type de couverture (4 pour Bardeaux en asphalte,\n" +
                         "    5 pour Métal (Bac Acier, Zinc), ou 6 pour Ardoise) : ");
         
         try {
            identifiant = clavier.nextInt();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (identifiant >= 4 && identifiant <= 6) {
               valide = true;
            } else {
               System.out.println("\n  L'identifiant du type de couverture est invalide!\n");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  L'identifiant du type de couverture est invalide!\n");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return identifiant;
   }
   
   /**
    * Saisit et valide la surface à couvrir
    * Inclut la gestion des exceptions
    * 
    * @return la surface validée (> 0)
    */
   public static float saisirEtValiderSurface() {
      float surface = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez la surface à couvrir en pied carré (supérieure à 0) : ");
         
         try {
            surface = clavier.nextFloat();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (surface > 0) {
               valide = true;
            } else {
               System.out.println("\n  La surface est invalide!\n");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  La surface est invalide!\n");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return surface;
   }
   
   /**
    * Saisit et valide le mode de paiement
    * 
    * @return le mode de paiement validé ('D' ou 'C')
    */
   public static char saisirEtValiderModePaiement() {
      String saisie = "";
      char mode = ' ';
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le mode de paiement (d ou D pour Débit, et c ou C pour Crédit): ");
         saisie = clavier.nextLine();
         
         if (saisie.length() == 1) {
            mode = Character.toUpperCase(saisie.charAt(0));
            
            if (mode == Facture.MODE_DEBIT || mode == Facture.MODE_CREDIT) {
               valide = true;
            } else {
               System.out.println("\n  Le mode de paiement est invalide!\n");
            }
         } else {
            System.out.println("\n  Le mode de paiement est invalide!\n");
         }
      }
      
      return mode;
   }
   
   /**
    * Saisit et valide le type de carte de crédit
    * 
    * @return le type de carte validé ('V' ou 'M')
    */
   public static char saisirEtValiderTypeCartCredit() {
      String saisie = "";
      char type = ' ';
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le type de la carte de crédit (V pour Visa, ou M pour MasterCard): ");
         saisie = clavier.nextLine();
         
         if (saisie.length() == 1) {
            type = Character.toUpperCase(saisie.charAt(0));
            
            if (type == CarteCredit.TYPE_VISA || type == CarteCredit.TYPE_MASTERCARD) {
               valide = true;
            } else {
               System.out.println("\n  Le type de carte est invalide!\n");
            }
         } else {
            System.out.println("\n  Le type de carte est invalide!\n");
         }
      }
      
      return type;
   }
   
   /**
    * Saisit et valide le numéro de carte de crédit
    * Format attendu : 16 chiffres
    * 
    * @return le numéro de carte validé
    */
   public static String saisirEtValiderNumeroCarteCredit() {
      String numero = "";
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le numéro de la carte de crédit (16 chiffres): ");
         numero = clavier.nextLine();
         
         // Validation : 16 chiffres
         if (numero.matches("\\d{16}")) {
            valide = true;
         } else {
            System.out.println("\n  Le numéro de carte est invalide!\n");
         }
      }
      
      return numero;
   }
   
   /**
    * Saisit et valide le mois d'expiration de la carte de crédit
    * Inclut la gestion des exceptions
    * 
    * @return le mois validé (1-12)
    */
   private static int saisirEtValiderMoisExpiration() {
      int mois = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez le mois d'expiration (1-12): ");
         
         try {
            mois = clavier.nextInt();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (mois >= MOIS_MIN && mois <= MOIS_MAX) {
               valide = true;
            } else {
               System.out.println("\n  Le mois d'expiration est invalide!\n");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  Le mois d'expiration est invalide!\n");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return mois;
   }
   
   /**
    * Saisit et valide l'année d'expiration de la carte de crédit
    * Inclut la gestion des exceptions
    * 
    * @return l'année validée (2025-2050)
    */
   private static int saisirEtValiderAnneeExpiration() {
      int annee = 0;
      boolean valide = false;
      
      while (!valide) {
         System.out.print("  Entrez l'année d'expiration (2025-2050): ");
         
         try {
            annee = clavier.nextInt();
            clavier.nextLine(); // Consommer le retour à la ligne
            
            if (annee >= ANNEE_MIN && annee <= ANNEE_MAX) {
               valide = true;
            } else {
               System.out.println("\n  L'année d'expiration est invalide!\n");
            }
         } catch (InputMismatchException e) {
            System.out.println("\n  L'année d'expiration est invalide!\n");
            clavier.nextLine(); // Vider le buffer
         }
      }
      
      return annee;
   }
   
   /**
    * Saisit et valide la date d'expiration de la carte de crédit
    * La date doit être supérieure ou égale à la date courante
    * 
    * @return la date d'expiration validée
    */
   public static YearMonth saisirEtValiderDateExpiration() {
      YearMonth dateExpiration = null;
      boolean valide = false;
      
      while (!valide) {
         int mois = saisirEtValiderMoisExpiration();
         int annee = saisirEtValiderAnneeExpiration();
         
         dateExpiration = YearMonth.of(annee, mois);
         YearMonth dateCourante = YearMonth.now();
         
         if (dateExpiration.compareTo(dateCourante) >= 0) {
            valide = true;
         } else {
            System.out.println("\n  Votre carte de crédit est expirée!\n");
         }
      }
      
      return dateExpiration;
   }
   
   /**
    * Demande à l'utilisateur d'appuyer sur ENTRÉE pour continuer
    */
   public static void pause() {
      System.out.print("\n  Appuyer sur <ENTREE> pour réafficher le menu...\n");
      clavier.nextLine();
   }

   /**
    * Point d'entrée du programme
    */
   public static void main(String[] args) {

      // Déclaration des variables locales
      boolean sortie = false;
      int choixMenu = 0;

      CarteCredit carteCredit;
      Client client;
      CouvertureToit couverture;
      Toit toit;
      ContratRenovationToit contrat;
      Facture facture;
      
      String prenom, nom, numeroTelephone, adresse;
      int identifiantToit, identifiantCouverture;
      float surface;
      char modePaiement;
      char typeCarteCredit;
      String numeroCarteCredit;
      YearMonth dateExpiration;

      // Lire le fichier des couvertures de toit disponibles
      ListeCouverturesToit.lireFichierListeCouverturesToit();

      // Afficher le message de bienvenue
      afficherMessageBienvenue();

      do {

         // Saisir et valider l'option choisie
         choixMenu = saisirEtValiderChoixMenu();

         switch (choixMenu) {
            
            case 1:
               
               // Afficher les types de couvertures disponibles
               ListeCouverturesToit.afficher();
               
               // Pause avant de réafficher le menu
               pause();
               
               break;

            case 2:
               
               // Saisir les informations du client
               prenom = saisirEtValiderPrenom();
               nom = saisirEtValiderNom();
               numeroTelephone = saisirEtValiderNumeroTelephone();
               adresse = saisirEtValiderAdresse();
  
               // Saisir le type de toit
               identifiantToit = saisirEtValiderIdentifiantTypeToit();

               // Saisir le type de couverture selon le type de toit
               if (identifiantToit == Toit.ID_TOIT_PLAT) {
                  identifiantCouverture = saisirEtValiderCouvertureToitPlat();
               } else {
                  identifiantCouverture = saisirEtValiderCouvertureToitEnPente();
               }
  
               // Saisir la surface à couvrir
               surface = saisirEtValiderSurface();

               // Saisir le mode de paiement
               modePaiement = saisirEtValiderModePaiement();
  
               // Si mode de paiement = Crédit, saisir les infos de la carte
               carteCredit = null;
               if (Character.toUpperCase(modePaiement) == Facture.MODE_CREDIT) {
                  typeCarteCredit = saisirEtValiderTypeCartCredit();
                  numeroCarteCredit = saisirEtValiderNumeroCarteCredit();
                  dateExpiration = saisirEtValiderDateExpiration();
                  
                  carteCredit = new CarteCredit(typeCarteCredit, numeroCarteCredit, dateExpiration);
               }
  
               // Créer l'objet Client
               client = new Client(prenom, nom, numeroTelephone, adresse, carteCredit);

               // Rechercher la couverture de toit
               couverture = ListeCouverturesToit.rechercherCouverture(identifiantCouverture);
              
               // Créer l'objet Toit
               toit = new Toit(identifiantToit, surface, couverture);
              
               // Créer l'objet ContratRenovationToit
               contrat = new ContratRenovationToit(client, toit);

               // Créer l'objet Facture
               facture = new Facture(modePaiement, contrat);

               // Calculer et afficher la facture
               facture.calculerSousTotal();
               facture.calculerMontantTPS();
               facture.calculerMontantTVQ();
               facture.calculerMontantTotal();
               facture.afficher();

               // Mettre à jour les rénovations
               ListeRenovations.mettreAJourRenovation(identifiantCouverture, 1, 
                                                     facture.getMontantTotal());
            
               // Pause avant de réafficher le menu
               pause();

               break;
               
            case 3:
            
               // Afficher le nombre de rénovations et montants totaux
               ListeRenovations.afficher();
               
               // Pause avant de réafficher le menu
               pause();
               
               break;

            case 4:

               // Écrire les rénovations dans le fichier
               ListeRenovations.ecrire();

               // Afficher le message de remerciement
               System.out.println("\n  Merci et à la prochaine ! ");
               
               sortie = true;
               break;

         }

      } while (!sortie);

   }

}
