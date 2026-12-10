package fr.btsciel;

import java.time.LocalTime;

public class Coureur extends Personne {
    private Categorie categorie;
    private LocalTime Temps;


    // Constructors
    public Coureur() {
    }

    public Coureur(String nom, String prenom, Genre genre, Categorie categorie, LocalTime temps) {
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

    public LocalTime getTemps() {
        return Temps;
    }

    public LocalTime setTemps(LocalTime temps) {
        return this.Temps = temps;
    }
}
