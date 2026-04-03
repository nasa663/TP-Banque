package Partie1;

public class CompteBancaire {
    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

    // Constructeur par défaut
    public CompteBancaire() {
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = "Inconnu";
        this.solde = 0;
        this.decouvertAutorise = 0;
    }

    // Constructeur paramétré
    public CompteBancaire(String titulaire, double solde, double decouvertAutorise) {
        nbComptes++;
        this.numero = nbComptes;
        setTitulaire(titulaire);
        this.solde = solde;
        setDecouvertAutorise(decouvertAutorise);
    }

    // Getters / Setters
    public int getNumero() { return numero; }

    public String getTitulaire() { return titulaire; }
    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.isEmpty())
            this.titulaire = titulaire;
        else
            System.out.println("Titulaire invalide.");
    }

    public double getSolde() { return solde; }

    public double getDecouvertAutorise() { return decouvertAutorise; }
    public void setDecouvertAutorise(double d) {
        if (d >= 0) this.decouvertAutorise = d;
        else System.out.println("Découvert ne peut pas être négatif.");
    }

    public static int getNbComptes() { return nbComptes; }
    public static double getTauxInteretAnnuel() { return tauxInteretAnnuel; }
    public static void setTauxInteretAnnuel(double taux) { tauxInteretAnnuel = taux; }

    // Méthodes
    public void deposer(double montant) {
        if (montant > 0) solde += montant;
        else System.out.println("Montant de dépôt invalide.");
    }

    public void retirer(double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise)
            solde -= montant;
        else
            System.out.println("Retrait refusé.");
    }

    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            this.retirer(montant);
            autre.deposer(montant);
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }

    public double calculerSoldeAvecInterets() {
        return solde * (1 + tauxInteretAnnuel);
    }

    public double calculerSoldeAvecInterets(double bonus) {
        return solde * (1 + tauxInteretAnnuel + bonus);
    }

    public void afficher() {
        System.out.println("Compte #" + numero + " | Titulaire: " + titulaire +
            " | Solde: " + solde + " | Découvert autorisé: " + decouvertAutorise);
    }
}