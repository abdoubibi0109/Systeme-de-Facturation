=================================================================
    TP3 - INF1120 - Système de facturation ETM
=================================================================

📁 CONTENU DU PROJET
--------------------
✅ 10 classes Java :
   1. CarteCredit.java
   2. Client.java
   3. CouvertureToit.java
   4. Toit.java
   5. Renovation.java
   6. ContratRenovationToit.java
   7. Facture.java
   8. ListeCouverturesToit.java
   9. ListeRenovations.java
   10. ProgrammePrincipal.java

✅ 2 fichiers CSV :
   - listeCouverturesToit.csv (données des couvertures disponibles)
   - lesRenovationsFaites.csv (sera mis à jour par le programme)

🚀 COMPILATION ET EXÉCUTION
----------------------------
1. Placer tous les fichiers .java et .csv dans le même dossier

2. Compiler avec :
   javac *.java

3. Exécuter avec :
   java ProgrammePrincipal

📝 FONCTIONNALITÉS IMPLÉMENTÉES
---------------------------------
✅ Option 1 : Affichage des types de couvertures avec prix et durées
✅ Option 2 : Facturation d'une rénovation complète
   - Saisie et validation des infos client
   - Choix du type de toit (plat ou en pente)
   - Choix de la couverture appropriée
   - Calcul automatique des taxes (TPS 5%, TVQ 9.975%)
   - Support des paiements Débit et Crédit
   - Validation de la carte de crédit avec date d'expiration
✅ Option 3 : Affichage du rapport des rénovations faites
✅ Option 4 : Sauvegarde et sortie du programme

🛡️ VALIDATIONS INCLUSES
-------------------------
✅ Gestion des exceptions pour toutes les saisies numériques
✅ Validation du prénom (2-25 caractères)
✅ Validation du nom (2-25 caractères)
✅ Validation du téléphone (format: (XXX) XXX-XXXX)
✅ Validation de l'adresse (10-80 caractères)
✅ Validation du type de toit (1 ou 2)
✅ Validation des couvertures selon le type de toit
✅ Validation de la surface (> 0)
✅ Validation du mode de paiement (D ou C)
✅ Validation du type de carte (V ou M)
✅ Validation du numéro de carte (16 chiffres)
✅ Validation de la date d'expiration (mois 1-12, année 2025-2050)
✅ Vérification que la carte n'est pas expirée

💡 ARCHITECTURE (ANALOGIE INFORMATIQUE)
----------------------------------------
Pense au système comme une application web moderne :

🎯 ProgrammePrincipal = Controller/Router
   → Gère les requêtes utilisateur et route vers les bonnes actions

📦 Classes métier (Client, Toit, etc.) = Modèles
   → Représentent les entités de la base de données

🗂️ ListeCouverturesToit/ListeRenovations = Repositories/DAOs
   → Gèrent la persistance et la lecture des données (CSV = mini DB)

💰 Facture = Service de calcul
   → Applique la logique métier (calculs de taxes, totaux)

Les classes sont DÉCOUPLÉES et réutilisables, c'est le principe SOLID !

🔄 WORKFLOW D'UNE FACTURATION
------------------------------
1. Saisie des données → Validation en temps réel
2. Création des objets (Client, Toit, Couverture)
3. Assemblage du Contrat
4. Génération de la Facture
5. Calculs automatiques (sous-total, TPS, TVQ, total)
6. Affichage formaté
7. Mise à jour des stats (pattern Observer-like)
8. Sauvegarde en CSV (persistence)

📊 FORMAT DES FICHIERS CSV
---------------------------
listeCouverturesToit.csv :
   type de toit;Identifiant;Type de couverture;Prix;Durée
   
lesRenovationsFaites.csv :
   Type de toit;Type de couverture;Nombre;Montant

⚠️ NOTES IMPORTANTES
---------------------
1. Tous les fichiers .java et .csv doivent être dans le MÊME dossier
2. Les fichiers CSV utilisent le point-virgule (;) comme séparateur
3. Le numéro de facture s'incrémente automatiquement
4. Les rénovations sont cumulées en mémoire jusqu'à la sortie
5. La sauvegarde se fait uniquement à l'option 4 (Quitter)

✨ CODE PROPRE ET BIEN STRUCTURÉ
---------------------------------
✅ Javadoc complet pour toutes les méthodes
✅ Noms de variables significatifs
✅ Constantes utilisées pour les valeurs magiques
✅ Indentation et espacement corrects
✅ Séparation des responsabilités (Single Responsibility)
✅ Encapsulation (attributs privés, getters/setters)
✅ Pas de code dupliqué

🎓 Bon travail et bonne chance pour la remise !
