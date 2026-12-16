package fr.btsciel;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Enumeration;

/**
 * @version 1.0
 * Coureur Class, used to create Coureur objects
 * Gives a unique ID to each coureur
 */
public class Coureur extends Personne {
    private Categorie categorie;
    private LocalTime Temps;
    private int coureurID;

    /** Empty Constructor
     *
     */
    public Coureur() {
    }

    /**Constructor with super.Person's parameters as well as Coureur's parameters
     *
     * @param nom
     * @param prenom
     * @param genre
     * @param categorie
     * @param temps
     */
    public Coureur(String nom, String prenom, Genre genre, Categorie categorie, LocalTime temps, int coureurID) {
        super(nom, prenom, genre);
        this.setCategorie(categorie);
        this.setTemps(temps);
        this.setCoureurID(coureurID);
    }

    /** Categorie Getter
     *
     * @return
     */
    public Categorie getCategorie() {
        return categorie;
    }


    /** Categorie Setter
     *
     * @return
     */
    public Categorie setCategorie(Categorie categorie) {
        return this.categorie = categorie;
    }

    /** Temps Getter
     *
     * @return
     */
    public LocalTime getTemps() {
        return Temps;
    }

    /** Temps Setter
     *
     * @return
     */
    public LocalTime setTemps(LocalTime temps) {
        return this.Temps = temps;
    }

    public int getCoureurID() {
        return this.coureurID;
    }
    public void setCoureurID(int ID) {
        this.coureurID = ID;
    }


}
