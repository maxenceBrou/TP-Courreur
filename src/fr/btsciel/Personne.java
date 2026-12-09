package fr.btsciel;

public class Personne {
    private String nom;
    private String prenom;
    private Genre genre;

    // Constructors
    public Personne() {
    }

    public Personne(String nom, String prenom, Genre genre) {
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setGenre(genre);
    }

    // Getters & Setters
    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
