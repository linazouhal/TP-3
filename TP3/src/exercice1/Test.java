package exercice1;
import java.util.ArrayList;
import java.util.Collections;

public class Test {

    public static void main(String[] args) {

        ArrayList<Personne> personnes = new ArrayList<>();

        personnes.add(new Personne("Lina", 21));
        personnes.add(new Personne("Yassine", 25));
        personnes.add(new Personne("Sara", 19));
        personnes.add(new Personne("Omar", 30));
        personnes.add(new Personne("Nour", 23));

        System.out.println("Liste non triée :");
        for (Personne p : personnes) {
            System.out.println(p);
        }

        Collections.sort(personnes);

        System.out.println("\nListe triée par âge :");
        for (Personne p : personnes) {
            System.out.println(p);
        }

        Personne recherche = new Personne("Sara", 19);
        System.out.println("\nSara existe ? " + personnes.contains(recherche));

        personnes.remove(recherche);

        System.out.println("\nListe après suppression :");
        for (Personne p : personnes) {
            System.out.println(p);
        }
    }
}