package fr.btsciel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;

public class Courses {
    public ArrayList<Coureur> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Coureur> courses) {
        this.courses = courses;
    }

    private ArrayList<Coureur> courses = new ArrayList<>();

     /** Reader Constructor, which extracts data from the "courses.txt" file,
     - Read line by line, one line equals one coureur
     - Split the datas regarding each coureur
     - Store everything in the getCourses ArrayList
      */
    public Courses() throws IOException {
        BufferedReader bR;
        String s;
        String[] sa;
        Path path = Paths.get("course.txt");
        bR = Files.newBufferedReader(path);
        int i =0;
        while (bR.ready()) {
            s = bR.readLine();
            if (s != null) {
                sa = s.split(",");
                if (sa.length == 5) {
                    Categorie c = Categorie.valueOf(sa[3].trim());
                    Genre genre = Genre.valueOf(sa[0]);
                    Coureur coureur = new Coureur();
                    coureur.setGenre(genre);
                    coureur.setCategorie(c);
                    coureur.setNom(sa[1].trim().toUpperCase());
                    coureur.setPrenom(sa[2].trim().substring(0, 1).toUpperCase()+ sa[2].toLowerCase().trim());
                    coureur.setTemps(LocalTime.ofSecondOfDay(Integer.parseInt(sa[4].trim())));
                    coureur.setCoureurID(i);
                    this.courses.add(coureur);
                }
            }
            i++;
        }
        bR.close();
    }

    /** Add coureur method, format error should be treated in the Main Class before entering the method
     - Adds a new line for each coureur
     - Information are stored this way : Genre, NAME, FirstName, Categorie, Duree

     */
    public void addCoureur(Coureur coureur) throws IOException{
        Path path = Paths.get("course.txt");
        BufferedWriter bW = Files.newBufferedWriter(path, Charset.defaultCharset() ,StandardOpenOption.APPEND);
        String ecriture = coureur.getGenre().toString() + ", " + coureur.getNom() + ", " +
                coureur.getPrenom() + ", " + coureur.getCategorie().toString() + ", " + coureur.getTemps().toSecondOfDay();
        bW.newLine();
        bW.write(ecriture);
        bW.close();
    }

    public void sortSurname(){
        this.courses.sort(Comparator.comparing(Coureur::getPrenom));
    }
    public void sortSurnameReversed(){
        this.courses.sort(Comparator.comparing(Coureur::getPrenom).reversed());
    }


    public void sortName(){
        this.courses.sort(Comparator.comparing(Coureur::getNom));
    }
    public void sortNameReversed(){
        this.courses.sort(Comparator.comparing(Coureur::getNom).reversed());
    }


    public void sortGenre(){
        this.courses.sort(Comparator.comparing(Coureur::getGenre));
    }


    public void sortCategorie(){
        this.courses.sort(Comparator.comparing(Coureur::getCategorie));
    }
    public void sortCategorieReversed(){
        this.courses.sort(Comparator.comparing(Coureur::getCategorie).reversed());
    }
}
