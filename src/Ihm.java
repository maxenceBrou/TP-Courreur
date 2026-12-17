import clavier.In;
import fr.btsciel.Categorie;
import fr.btsciel.Coureur;
import fr.btsciel.Courses;
import fr.btsciel.Genre;

import java.io.IOException;
import java.sql.SQLOutput;
import java.time.LocalTime;
import java.util.*;


public class Ihm {

    public static Courses coureurs;


    public static void main(String[] args) {
        try {
            coureurs = new Courses();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        boolean flag = true;
        do {
            System.out.println("Menu d'affichage des coureurs:");
            System.out.println("[1] Liste des coureus par ordre alphabétique de leur nom");
            System.out.println("[2] Liste des coureurs par ordre aphabétique décroissant de leur nom");
            System.out.println("[3] Liste des coureurs par ordre alphabétique de leur prénom");
            System.out.println("[4] Liste des coureurs par ordre alphabétique décroissant de leur prénom");
            System.out.println("[5] Liste des coureurs par ordre de classement croissant");
            System.out.println("[6] Liste des coureurs par ordre de classement décroissant");
            System.out.println("[7] Liste des coureurs par ordre d'ID croissant");
            System.out.println("[8] Ajouter un coureur");
            System.out.println("[9] Supprimer un coureur");
            System.out.println("[10] Modifier un coureur");
            System.out.println("[11] Sauvegarder les modifications");
            System.out.println("Appuyer sur une autre touche pour quitter le programme");
            switch (In.readString()) {
                case "1":
                    coureurs.sortName();
                    lister();
                    break;
                case "2":
                    coureurs.sortNameReversed();
                    lister();
                    break;
                case "3":
                    coureurs.sortSurname();
                    lister();
                    break;
                case "4":
                    coureurs.sortSurnameReversed();
                    lister();
                    break;
                case "5":
                    coureurs.sortCategorie();
                    lister();
                    break;
                case "6":
                    coureurs.sortCategorieReversed();
                    lister();
                    break;
                case "7":
                    coureurs.sortID();
                    lister();
                    break;
                case "8":
                    writer();
                    break;
                case "9": //
                    coureurs.sortID();
                    lister();
                    System.out.println("Quelle est l'ID du coureur que vous souhaitez supprimer ?");
                    coureurs.deleteUser(In.readInteger());
                    break;
                case "10":
                    coureurs.sortID();
                    lister();
                    System.out.println("Quelle est l'ID du coureur que vous souhaitez modifier ?");
                    coureurs.modifyUser(In.readInteger());
                    writer();
                    break;
                case "11":
                    try {
                        coureurs.saveData();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    lister();
                    System.out.println("Sauvegarder dans le fichier : course.txt");
                    break;
                default:
                    flag = false;
                    break;
            }


        } while (flag);
    }

    /**
     * lister Method to output all of the data
     * One runner on each row
     */
    public static void lister() {
        for (Coureur c : coureurs.getCourses()) {
            System.out.printf("%-8d %-3s %-15s %-15s %-8s %s \n", c.getCoureurID(), c.getGenre(), c.getNom(), c.getPrenom(),
                    c.getCategorie(), c.getTemps());
        }
    }

    /**
     * writer Method creating a Coureur object, with properly formatted data
     * then calling Courses(Coureur coureur) Constructor to the new runner to a new line in the .txt file
     */
    public static void writer() {
        Coureur coureur = new Coureur();
        System.out.println("1 pour Homme | 2 pour Femme");
        int choix;
        choix = In.readInteger();
        switch (choix) {
            case 1:
                coureur.setGenre(Genre.M);
                break;
            case 2:
                coureur.setGenre(Genre.F);
                break;
        }

        System.out.println("Rentrer le nom du coureur");
        String nom = In.readString().toUpperCase().trim();
        coureur.setNom(nom);

        System.out.println("Saisir le prénom du coureur");
        String prenom = In.readString().toLowerCase().trim();
        prenom = prenom.substring(0, 1).toUpperCase() + prenom.substring(1);
        coureur.setPrenom(prenom);

        System.out.println("Saisir la categorie du coureur \n[1] Elite_1\n[2] Elite_2\n" +
                "[3] M1\n[4] M2\n[5] M3\n[6] M4\n[7] M5\n[8] M6\n[9] M7\n[10] M8\n[11] M9");
        choix = In.readInteger();
        ArrayList<Categorie> cat = new ArrayList<>(Arrays.asList(Categorie.values()));
        coureur.setCategorie(cat.get(choix - 1));

        System.out.println("Saisir le temps du coureur en seconde");
        int duree = In.readInteger();
        coureur.setTemps(LocalTime.ofSecondOfDay(duree));
        try {
            coureurs.addCoureur(coureur);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
