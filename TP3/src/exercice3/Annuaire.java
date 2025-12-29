package exercice3;

public class Annuaire {

    private java.util.HashMap<String, Contact> contacts;

    public Annuaire() {
        contacts = new java.util.HashMap<String, Contact>();
    }

    public void ajouterContact(Contact c) {
        contacts.put(c.getNom(), c);
    }

    public Contact rechercherContact(String nom) {
        return contacts.get(nom);
    }

    public void supprimerContact(String nom) {
        contacts.remove(nom);
    }

    public void afficherContactsTries() {
        java.util.TreeMap<String, Contact> treeMap =
                new java.util.TreeMap<String, Contact>(contacts);

        for (Contact c : treeMap.values()) {
            System.out.println(c);
        }
    }

    public static void main(String[] args) {

        Annuaire annuaire = new Annuaire();

        annuaire.ajouterContact(new Contact("Lina", "0612345678"));
        annuaire.ajouterContact(new Contact("Yassine", "0623456789"));
        annuaire.ajouterContact(new Contact("Sara", "0634567890"));
        annuaire.ajouterContact(new Contact("Amine", "0645678901"));
        annuaire.ajouterContact(new Contact("Nora", "0656789012"));

        System.out.println("Recherche Lina :");
        Contact c = annuaire.rechercherContact("Lina");
        if (c != null) {
            System.out.println(c);
        } else {
            System.out.println("Contact introuvable");
        }

        annuaire.supprimerContact("Sara");

        System.out.println("\nContacts par ordre alphabétique :");
        annuaire.afficherContactsTries();
    }
}