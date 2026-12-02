package model;
import java.util.List;

@SuppressWarnings({"java:S107","all"})
public class Studente extends Utente {
    String matricola;
    AnnoCorso annoDiCorso;
    String facolta;
    Orario o;

    /**
     * Constructor of class Studente:
     * @param nome
     * @param cognome
     * @param email
     * @param login
     * @param password
     * @param matricola
     * @param annoDiCorso
     * @param facoltà
     */
    @SuppressWarnings({"java:S107","all"})
    public Studente(String nome,String cognome,String email,String login,String password,String matricola,AnnoCorso annoDiCorso,String facolta) {
        super(nome,cognome,email,login,password);
        this.matricola=matricola;
        this.annoDiCorso=annoDiCorso;
        this.facolta=facolta;
        this.o=new Orario(annoDiCorso);
    }
    /**
     * Shows to the user the timetable with all lessons
     * @return o
     */
    public List<Lezione> visualizzaOrario(Orario o) {
        return o.getLezioni();
    }


}