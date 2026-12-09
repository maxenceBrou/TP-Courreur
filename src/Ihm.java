import fr.btsciel.Coureur;
import fr.btsciel.Courses;
import fr.btsciel.Genre;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;


public class Ihm {
    public static void main(String[] args) {

        try {
            Courses coureurs = new Courses();
            for(Coureur c : coureurs.getCourses()){
                System.out.println(c.getNom() + " " +  c.getPrenom() + " " + c.getGenre() + " " + c.getCategorie() + " " + c.getTemps());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // for (Coureur coureurs :)

    }
}
