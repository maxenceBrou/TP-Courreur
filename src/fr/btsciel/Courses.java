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



    public Courses() throws IOException {
        BufferedReader bR;
        String s;
        String[] sa;
        Path path = Paths.get("course.txt");
        bR = Files.newBufferedReader(path);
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
                    this.courses.add(coureur);
                }
            }
        }
        bR.close();
    }
    public Courses(String genre, String nom, String prenom, String classement, String temps) throws IOException{
        Path path = Paths.get("course.txt");
        BufferedWriter bW = Files.newBufferedWriter(path, Charset.defaultCharset() ,StandardOpenOption.APPEND);
        String[] coureur = {genre, nom, prenom, classement, temps};
        String ecriture = String.join(", ", coureur);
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
