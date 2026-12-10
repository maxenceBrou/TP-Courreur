import clavier.In;
import fr.btsciel.Coureur;
import fr.btsciel.Courses;
import fr.btsciel.Genre;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;


public class Ihm {

    public static Courses coureurs;


    public static void main(String[] args) {
        try {
            coureurs = new Courses();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        do {
            System.out.println("Menu d'affichage des coureurs:");
            System.out.println("[1] Liste des coureus par ordre alphabétique de leur nom");
            System.out.println("[2] Liste des coureurs par ordre aphabétique décroissant de leur nom");
            System.out.println("[3] Liste des coureurs par ordre alphabétique de leur prénom");
            System.out.println("[4] Liste des coureurs par ordre alphabétique décroissant de leur prénom");
            System.out.println("[5] Liste des coureurs par ordre de classement croissant");
            System.out.println("[6] Liste des coureurs par ordre de classement décroissant");
            System.out.println("[7] Ajouter un coureur");
            System.out.println("[8] Supprimer un coureur");
            System.out.println("[9] Modifier un coureur");
            System.out.println("[10] Sauvegarder la liste des coureurs");
            switch (In.readInteger()) {
                case 1:
                    coureurs.sortName();
                    lister();
                    break;
                case 2:
                    coureurs.sortNameReversed();
                    lister();
                    break;
                case 3:
                    coureurs.sortSurname();
                    lister();
                    break;
                case 4:
                    coureurs.sortSurnameReversed();
                    lister();
                    break;
                case 5:
                    coureurs.sortCategorie();
                    lister();
                    break;
                case 6:
                    coureurs.sortCategorieReversed();
                    lister();
                    break;/*
                case 7:
                    gestion.sortNbrHabitant();
                    System.out.print("Le pays le plus peuplé est : " + gestion.pays[26].getNom() + " avec " + (gestion.pays[26].getNbrHabitant()) + " millions d'habitant");
                    break;
                case 8:
                    gestion.sortSuperficie();
                    System.out.println("Le pays avec la plus grande superficie est: " + gestion.pays[26].getNom() + " avec " + gestion.pays[26].getSuperficie() + " km²");
                    break;
                case 9:
                    System.out.println("L'Union Européenne a une superficie totale de: " + gestion.superficieTotal() + " km²");
                    break;
                case 10:
                    System.out.printf("%s %.2f %s", "L'Union Européenne a une population totale de: ", gestion.habitantTotal(), " millions d'habitants\n");
                    break;
                case 11:
                    System.out.printf("%s %.1f %s", "L'Union Européenne a une densité de: ", gestion.densiteTotal(), " habitants par km²\n");
                    break;*/
            }


        } while(true);
    }
    public static void lister (){
        for(Coureur c : coureurs.getCourses()){
            System.out.println( c.getGenre() + "\t" + c.getNom() + "\t" +  c.getPrenom() + "\t" +
                    c.getCategorie() + "\t" + c.getTemps());
        }
    }
}
