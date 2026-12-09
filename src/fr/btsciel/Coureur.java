package fr.btsciel;

public class Coureur extends Personne {
    private Categorie categorie;
    private int Temps;


    // Constructors
    public Coureur() {
    }

    public Coureur(String nom, String prenom, Genre genre, Categorie categorie, int temps) {
        super(nom, prenom, genre);
        this.setCategorie(categorie);
        this.setTemps(temps);
    }

    // Getters & Setters
    public Categorie getCategorie() {
        return categorie;
    }

    public Categorie setCategorie(Categorie categorie) {
        return this.categorie = categorie;
    }

    public int getTemps() {
        return Temps;
    }

    public int setTemps(int temps) {
        return this.Temps = temps;
    }
}
