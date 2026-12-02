package model;
import java.time.*;
import java.util.*;
@SuppressWarnings({"java:S107","all"})
public class Insegnamento {
    /**
     * Class {@code Insegnamento}
     */
    private final String nomeIns;
    private final LocalDate dataInizio;
    private final LocalDate dataFine;
    private final boolean attivoManuale;
    private Docente d;
    private final int cfu;
    ArrayList<Lezione> l=new ArrayList<>();
    /**
     * Constructor of class {@code Insegnamento}
     * @param insegnamento: Describes a name of a course
     * @param dataInizio: Describes the start date of a course
     * @param dataFine: Describes the end date of a course
     * @param d: Describes an instructor teaching a course
     * @param cfu: Used to describe the number of university credits
     */
    public Insegnamento(String insegnamento,LocalDate dataInizio,LocalDate dataFine,Docente d,int cfu) {
        this.nomeIns = insegnamento;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.attivoManuale = true;
        this.d=d;
        this.cfu=cfu;
    }
    /**
     * Metodo isAttivo returns true if the course is active and in activity time, false else.
     * @return attivoManuale,inPeriodo
     */
    public boolean isAttivo() {
        LocalDate oggi = LocalDate.now(ZoneId.systemDefault());
        boolean inPeriodo = (oggi.isEqual(dataInizio) || oggi.isAfter(dataInizio)) &&
                (oggi.isEqual(dataFine) || oggi.isBefore(dataFine));

        return attivoManuale && inPeriodo;
    }
    /**
     *  Add a lesson in a course
     * @param l: because a course consists of multiple lessons
     */
    public void addLezione(Lezione l) {
        if (l != null) {
            this.l.add(l);
        }
    }

    /**
     *  Removes a lesson from a course
     * @param l: a lesson
     */
    public void removeLezione(Lezione l) {
        this.l.remove(l);
    }

    /**
     *  Returns the list of lessons in a course
     * @return l
     */
    public List<Lezione> getLezioni() {
        return Collections.unmodifiableList(l);
    }
    /**
     * Returns the teacher of a course
     * @return docente
     */
    public Docente getDocente() {
        return d;
    }
    /**
     * Returns the number of CFU of a course
     * @return CFU
     */
    public int getCFU() {
        return cfu;
    }
    /**
     * Returns course name
     * @return nomeIns
     */
    public String getNomeIns() {
        return nomeIns;
    }
    @Override
    public String toString() {
        return "Insegnamento [nomeIns= " + nomeIns + ", dataInizio= " + dataInizio + ", dataFine= " + dataFine
                + ", CFU= " + cfu + "]";
    }

    /**
     * Set a new teacher of a course
     * @param docente
     */
    public void setDocente(Docente docente) {
        this.d=docente;
    }
}

