public class PoupeeRusse {

    // --- Attributs ---
    private int taille;                   // Taille de la poupée
    private boolean ouverte;              // true = ouverte, false = fermée
    private PoupeeRusse contient;         // Référence à la poupée contenue
    private PoupeeRusse contenueDans;     // Référence à la poupée qui la contient

    // --- Constructeur ---
    public PoupeeRusse(int taille) {
        this.taille = taille;
        this.ouverte = false; // une poupée est fermée par défaut
        this.contient = null;
        this.contenueDans = null;
    }

    // --- Méthode ouvrir ---
    public void ouvrir() {
        if (!ouverte && contenueDans == null) {
            ouverte = true;
            System.out.println("La poupée de taille " + taille + " est maintenant ouverte.");
        } else {
            System.out.println("Impossible d'ouvrir : la poupée est déjà ouverte ou elle est à l'intérieur d'une autre poupée.");
        }
    }

    // --- Méthode fermer ---
    public void fermer() {
        if (ouverte && contenueDans == null) {
            ouverte = false;
            System.out.println("La poupée de taille " + taille + " est maintenant fermée.");
        } else {
            System.out.println("Impossible de fermer : la poupée est déjà fermée ou elle est à l'intérieur d'une autre poupée.");
        }
    }

    // --- Méthode placerDans ---
    public void placerDans(PoupeeRusse p) {
        if (this.contenueDans != null) {
            System.out.println("Cette poupée est déjà placée dans une autre.");
        } else if (p.contient != null) {
            System.out.println("La poupée " + p.taille + " contient déjà une autre poupée.");
        } else if (!p.ouverte) {
            System.out.println("Impossible de placer : la poupée " + p.taille + " est fermée.");
        } else if (this.ouverte) {
            System.out.println("Impossible de placer : la poupée " + this.taille + " doit être fermée avant d'être placée.");
        } else if (this.taille >= p.taille) {
            System.out.println("Impossible : la poupée à placer doit être plus petite que celle qui la contient.");
        } else {
            // placement réussi
            p.contient = this;
            this.contenueDans = p;
            System.out.println("La poupée " + this.taille + " est placée dans la poupée " + p.taille);
        }
    }

    // --- Méthode sortirDe ---
    public void sortirDe(PoupeeRusse p) {
        if (this.contenueDans == p && p.ouverte) {
            p.contient = null;
            this.contenueDans = null;
            System.out.println("La poupée " + this.taille + " est sortie de la poupée " + p.taille);
        } else {
            System.out.println("Impossible de sortir : la poupée " + this.taille + " n'est pas dans la poupée " + p.taille + " ou celle-ci est fermée.");
        }
    }

    // --- toString (pour afficher l'état d'une poupée) ---
    public String toString() {
        return "Poupée(taille=" + taille +
                ", ouverte=" + ouverte +
                ", contient=" + (contient != null ? contient.taille : "aucune") +
                ", contenueDans=" + (contenueDans != null ? contenueDans.taille : "aucune") +
                ")";
    }
}