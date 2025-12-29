package exercice2;



public class Personne implements Comparable<Personne> {
	private String nom;
	private int age;
	public Personne(String n,int a) {
		this.nom=n;
		this.age=a;
	};
	  public String getNom() {
	        return this.nom;
	    }

	    public int getAge() {
	        return this.age;
	    }
	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Personne)) return false;
	        Personne personne = (Personne) o;
	        return this.age == personne.age && this.nom.equals(personne.nom);
	    }
	    
	    @Override
	    public int hashCode() {
	        int result = 17;        
	        result = 31 * result + age;
	        result = 31 * result + (nom != null ? nom.hashCode() : 0);
	        return result;
	    }

	   
	    @Override
	    public int compareTo(Personne p) {
	        return this.age - p.age; 
	    }

	    @Override
	    public String toString() {
	        return "Personne{nom='" + nom + "', age=" + age + "}";
	    }
	    
}