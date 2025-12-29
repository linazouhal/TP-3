package exercice4;

import java.util.LinkedList;
import java.util.HashSet;

public class TestCollections {

    public static void main(String[] args) {

        LinkedList<Etudiant> listeEtudiants = new LinkedList<>();

        Etudiant e1 = new Etudiant(1, "Ali");
        e1.addNote(14);
        e1.addNote(16);

        Etudiant e2 = new Etudiant(2, "Sara");
        e2.addNote(12);
        e2.addNote(15);

        Etudiant e3 = new Etudiant(3, "Yassine");
        e3.addNote(10);
        e3.addNote(13);

        Etudiant e4 = new Etudiant(4, "Lina");
        e4.addNote(18);
        e4.addNote(17);

        Etudiant e5 = new Etudiant(1, "Ali"); 
        e5.addNote(20);

        listeEtudiants.add(e1);
        listeEtudiants.add(e2);
        listeEtudiants.add(e3);
        listeEtudiants.add(e4);
        listeEtudiants.add(e5);

        System.out.println("LinkedList :");
        for (Etudiant e : listeEtudiants) {
            System.out.println(e);
        }

        HashSet<Etudiant> setEtudiants = new HashSet<>(listeEtudiants);

        System.out.println("\nHashSet :");
        for (Etudiant e : setEtudiants) {
            System.out.println(e);
        }
    }
}

