package model;
import java.time.LocalTime;
@SuppressWarnings({"java:S107","all"})
public class Lezione {
    private GiornoSettimana giorno;
    private LocalTime oraInizio;
    private LocalTime oraFine;
    private final Insegnamento insegnamento;
    private Aula aula;
    private Docente d;
    private final Responsabile r;
    private Orario o;
    /**
     * Constructor of class Lezione
     * @param giorno: describes a lesson day
     * @param oraInizio: describes the lesson start time
     * @param oraFine: describes the lesson end time
     * @param i: describes a course which a lesson is dedicated
     * @param a: describes a classroom where a lesson is held
     * @param r: describes an admin of lesson
     */
    public Lezione(GiornoSettimana giorno,LocalTime oraInizio,LocalTime oraFine,Insegnamento i,Aula a,Responsabile r,Orario o) {
        this.giorno=giorno;
        this.oraInizio=oraInizio;
        this.oraFine=oraFine;
        this.insegnamento=i;
        this.aula=a;
        this.r=r;
        this.o=o;
    }
    /**
     * Returns a course
     * @return insegnamento
     */
    public Insegnamento getInsegnamento() {
        return insegnamento;
    }
    /**
     * Returns a classroom
     * @return aula
     */
    public String getAula() {
        return aula.getNomeAula();
    }
    /**
     * Returns the teacher of the lesson
     * @return docente
     */
    public Docente getDocente() {
        return this.insegnamento.getDocente();
    }
    /**
     * Set the teacher through a method object class Insegnamento
     * @param i:object of class Insegnamento
     */
    public void setDocente(Insegnamento i) {
        this.d=i.getDocente();
    }
    /**
     * Returns the admin of lesson
     * @return responsabile
     */
    public Responsabile getResponsabile() {
        return r;
    }
    /**
     * Returns the day of lesson
     * @return giorno
     */
    public GiornoSettimana getGiorno() {
        return giorno;
    }
    /**
     * Returns the start time of lesson
     * @return oraInizio
     */
    public LocalTime getOraInizio() {
        return oraInizio;
    }
    /**
     * Returns the end time of lesson
     * @return oraFine
     */
    public LocalTime getOraFine() {
        return oraFine;
    }
    /**
     * Set appartenence timetable
     * @param o: describes a university timetable
     */
    public void setOrario(Orario o) {
        this.o=o;
    }
    /**
     * Returns appartenence timetable
     * @return orario
     */
    public Orario getOrario() {
        return o;
    }
    @Override
    public String toString() {
        return "Lezione [giorno=" + giorno + ", oraInizio=" + oraInizio + ", oraFine=" + oraFine + ", insegnamento="
                +(insegnamento!=null ?insegnamento.getNomeIns():"N/D") + ", aula="  +(aula!=null ?aula.getNomeAula():"N/D")+", docente= " + (insegnamento!=null && insegnamento.getDocente()!=null ? insegnamento.getDocente().getNome()+" "+insegnamento.getDocente().getCognome():"N/D") + ", responsabile=" +(r!=null ? r.getNome()+" "+r.getCognome():"N/D") + "]";
    }
    /**
     * Set a new day of lesson
     * @param nuovoGiorno:
     */
    public void setGiorno(GiornoSettimana nuovoGiorno) {
        this.giorno=nuovoGiorno;

    }
    /**
     * Set a new start time of lesson
     * @param orarioIniziale:
     */
    public void setOraInizio(LocalTime orarioIniziale) {
        this.oraInizio=orarioIniziale;

    }
    /**
     * Set a new end time of lesson
     * @param orarioFinale:
     */
    public void setOraFine(LocalTime orarioFinale) {
        this.oraFine=orarioFinale;

    }
    /**
     * Set a new classroom to the lesson
     * @param aula2:
     */
    public void setAula(Aula aula2) {
        this.aula=aula2;

    }


}


