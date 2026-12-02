package model;
import java.util.*;
@SuppressWarnings({"java:S107","all"})
/**
 * Class {@code Orario} used to containing all the lessons
 */
public class Orario {
    private AnnoCorso anno;
   private ArrayList<Lezione> l;
    /**
     * Constructor of class {@code Orario}
     * @param anno:describes the year of the timetable
     */
    public Orario(AnnoCorso anno) {
        this.l=new ArrayList<>();
        this.anno=anno;
    }

    @Override
    public String toString() {
        return "Orario[anno= "+anno+"]";
    }
    /**
     * Add a lesson to the timetable
     * @param l: describes a lesson into the timetable
     */
    public void aggiungiLezione(Lezione l) {
        this.l.add(l);
    }
    /**
     * Remove a lesson from the timetable
     * @param l:describes a lesson in the timetable
     */
    public void rimuoviLezione(Lezione l) {
        this.l.remove(l);
    }
    /**
     * Get all the lessons in the timetable
     * @return l
     */
    public List<Lezione> getLezioni(){
        return l;
    }
}


