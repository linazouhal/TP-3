package exercice5;
import exercice4.Etudiant;
import java.util.HashMap;

public class Groupe {

    private String nomGroupe;
    private HashMap<Integer, Etudiant> etudiants;

    public Groupe(String nomGroupe) {
        this.nomGroupe = nomGroupe;
        this.etudiants = new HashMap<>();
    }

    
    public void ajouterEtudiant(Etudiant e) {
        etudiants.put(e.hashCode(), e); 
       
    }

   
    public Etudiant rechercherEtudiant(int matricule) {
        return etudiants.get(matricule);
    }

   
    public void supprimerEtudiant(int matricule) {
        etudiants.remove(matricule);
    }

    
    public void afficher() {
        for (Etudiant e : etudiants.values()) {
            System.out.println(e);
        }
    }
}