package model;
import java.util.*;
@SuppressWarnings({"java:S107","all"})
public class Docente extends Utente {
    /**
     * Class <b>{@code Docente}</b> subclass of <b>{@code Utente}</b>
     */

    private final List<SpostamentoLezione> richiesteSpostamento;
    private final List<Lezione> lezioni;
    private final List<Insegnamento>insegnamenti;

    /**
     * Constructor of class <b>{@code Docente}</b>
     * @param nome:
     * @param cognome:
     * @param email:
     * @param password:
     * @param login:
     */
    public Docente(String nome, String cognome, String email, String login, String password) {
        super(nome, cognome, email, login, password);
        this.insegnamenti=new ArrayList<>();
        this.richiesteSpostamento = new ArrayList<>();
        this.lezioni = new ArrayList<>();
    }
    /**
     * Add a request
     * @param spostamento: an object of class Spostamento Lezione
     */
    public void richiedeSpostamento(SpostamentoLezione spostamento) {
        if (spostamento != null) {
            this.richiesteSpostamento.add(spostamento);
        }
    }

    /**
     * Add a lesson
     * @param lezione: an object of class Lezione
     */
    public void addLezione(Lezione lezione) {
        if (lezione != null && !this.lezioni.contains(lezione)) {
            this.lezioni.add(lezione);
        }
    }
    /**
     * Returns the requests
     * @return richiesteSpostamento
     */
    public List<SpostamentoLezione> getRichiesteSpostamento() {
        return richiesteSpostamento;
    }
    /**
     * Returns all the lessons
     * @return lezioni
     */
    public List<Lezione> getLezioni() {
        return lezioni;
    }
    @Override
    public String toString() {
        return "Docente[nome: "+nome+" cognome: "+cognome+"]";
    }
    /**
     * Allows to a teacher to add a course
     * @param i
     */
    public void aggiungiInsegnamenti(Insegnamento i) {
        if(i!=null && this.insegnamenti.contains(i)){
            this.insegnamenti.add(i);
            i.setDocente(this);
        }
    }
}

