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


        coureurs.sortGenre();
        lister();
        // for (Coureur coureurs :)

    }

    public static void lister (){
        for(Coureur c : coureurs.getCourses()){
            System.out.println( c.getGenre() + " " + c.getNom() + " " +  c.getPrenom() + " " +
                    c.getCategorie() + " " + c.getTemps());
        }
    }
}
