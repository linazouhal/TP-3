package exercice5;
import java.util.TreeMap;
import java.util.Map;
import exercice4.Etudiant;

public class TestCollections {

    public static void main(String[] args) {

        TreeMap<Integer, Etudiant> mapEtudiants = new TreeMap<>();

        Etudiant e1 = new Etudiant(3, "Yassine");
        Etudiant e2 = new Etudiant(1, "Ali");
        Etudiant e3 = new Etudiant(2, "Sara");

        mapEtudiants.put(3, e1);
        mapEtudiants.put(1, e2);
        mapEtudiants.put(2, e3);

        System.out.println("TreeMap (triée par matricule) :");

        for (Map.Entry<Integer, Etudiant> entry : mapEtudiants.entrySet()) {
            System.out.println("Matricule : " + entry.getKey()
                    + " -> " + entry.getValue());
        }
    }
}