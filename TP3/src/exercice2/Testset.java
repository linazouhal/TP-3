package exercice2;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.Comparator;

public class Testset {

    public static void main(String[] args) {

        Set<Personne> hashSet = new HashSet<>();
        Set<Personne> treeSet = new TreeSet<>();

        Personne p1 = new Personne("Lina", 20);
        Personne p2 = new Personne("Yassine", 22);
        Personne p3 = new Personne("Sara", 21);
        Personne p4 = new Personne("Lina", 20); // doublon
        Personne p5 = new Personne("Amine", 23);

        hashSet.add(p1);
        hashSet.add(p2);
        hashSet.add(p3);
        hashSet.add(p4);
        hashSet.add(p5);

        treeSet.add(p1);
        treeSet.add(p2);
        treeSet.add(p3);
        treeSet.add(p4);
        treeSet.add(p5);

        System.out.println("=== HashSet ===");
        for (Personne p : hashSet) {
            System.out.println(p);
        }

        System.out.println("\n=== TreeSet (tri naturel : nom croissant) ===");
        for (Personne p : treeSet) {
            System.out.println(p);
        }

       
        Set<Personne> treeSetDesc = new TreeSet<>(
            new Comparator<Personne>() {
                @Override
                public int compare(Personne p1, Personne p2) {
                    return p2.getNom().compareTo(p1.getNom());
                }
            }
        );

        treeSetDesc.addAll(hashSet);

        System.out.println("\n=== TreeSet (nom décroissant) ===");
        for (Personne p : treeSetDesc) {
            System.out.println(p);
        }
    }
}