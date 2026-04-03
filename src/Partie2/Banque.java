package Partie2;

import Partie1.CompteBancaire;

public class Banque {
    private String nom;
    private CompteBancaire[] comptes;
    private int nbActuels;

    public Banque(String nom, int capacite) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capacite];
        this.nbActuels = 0;
    }

    public void ajouterCompte(CompteBancaire c) {
        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
        } else {
            System.out.println("Banque pleine, impossible d'ajouter le compte.");
        }
    }

    public void afficherTous() {
        System.out.println("=== Comptes de la banque: " + nom + " ===");
        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
        }
    }
}