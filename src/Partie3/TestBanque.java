package Partie3;

import Partie1.CompteBancaire;
import Partie2.Banque;

public class TestBanque {
    public static void main(String[] args) {

        // 1. Créer la banque
        Banque banque = new Banque("MarocBank", 1500);

        // 2. Créer 3 comptes
        CompteBancaire c1 = new CompteBancaire("Ali", 1000, 500);
        CompteBancaire c2 = new CompteBancaire("Sara", 2000, 300);
        CompteBancaire c3 = new CompteBancaire("Youssef", 500, 200);

        // 3. Ajouter à la banque
        banque.ajouterCompte(c1);
        banque.ajouterCompte(c2);
        banque.ajouterCompte(c3);

        // 4. Dépôt/retrait sur c1, virement c2 -> c3
        c1.deposer(200);
        c1.retirer(300);
        c2.virementVers(c3, 400);

        // 5. Afficher tous les comptes
        banque.afficherTous();

        // 6. Calculer solde avec intérêts pour c2
        System.out.println("Solde avec intérêts c2: " + c2.calculerSoldeAvecInterets());
        System.out.println("Solde avec bonus 0.015: " + c2.calculerSoldeAvecInterets(0.015));

        // 7. Infos globales
        System.out.println("Nombre total de comptes: " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt annuel: " + CompteBancaire.getTauxInteretAnnuel());
    }
}