package exercice3;

public class Contact {

    private String nom;
    private String telephone;

    public Contact(String n, String tel) {
        this.nom = n;
        this.telephone = tel;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String n) {
        this.nom = n;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String tel) {
        this.telephone = tel;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Contact)) return false;

        Contact c = (Contact) obj;
        return nom.equals(c.nom);
    }

    @Override
    public int hashCode() {
        return nom.hashCode();
    }

    @Override
    public String toString() {
        return this.nom + " : " + this.telephone;
    }
}