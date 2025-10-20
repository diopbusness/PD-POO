import java.util.LinkedList;

public class ListePoupee extends LinkedList<PoupeeRusse> {
    // pas d’autres attributs nécessaires
}
@Override
public boolean add(PoupeeRusse p) {
    // Si la liste est vide, on ajoute directement
    if (this.isEmpty()) {
        if (p.estOuverte() && p.estVide()) {
            return super.add(p);
        } else {
            System.out.println("Erreur : la première poupée doit être ouverte et vide.");
            return false;
        }
    }


    // Vérification des conditions
    if (!derniere.estOuverte() && derniere.getTaille() < p.getTaille() && p.estOuverte() && p.estVide()) {
        return super.add(p);
    } else {
        System.out.println("Conditions non respectées : impossible d’ajouter la poupée " + p.getTaille());
        return false;
    }
}