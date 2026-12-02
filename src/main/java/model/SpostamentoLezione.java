package model;
import java.time.*;
@SuppressWarnings({"java:S107","all"})
public class SpostamentoLezione {
    private int idSpostamento;
    private LocalTime nuovoOrarioIniziale;
    private GiornoSettimana nuovoGiorno;
    private LocalTime nuovoOrarioFinale;
    private Stato stato;
    private Aula aula;
    private Lezione l;
    private Responsabile r;
    /**
     *Constructor of class Spostamento Lezione:
     * @param id:identifies each request
     * @param l: reference lesson
     * @param orarioIniziale: start time of rescheduling lesson
     * @param nuovoGiorno: day of rescheduling lesson
     * @param nuovoOrarioFinale: end time of rescheduling lesson
     */
    public SpostamentoLezione(int id,Lezione l,LocalTime orarioIniziale,GiornoSettimana nuovoGiorno,LocalTime nuovoOrarioFinale) {
        this.idSpostamento=id;
        this.l=l;
        this.nuovoOrarioIniziale=orarioIniziale;
        this.nuovoGiorno=nuovoGiorno;
        this.nuovoOrarioFinale=nuovoOrarioFinale;
        this.stato=Stato.IN_ATTESA;
    }
    /**
     * Return the lesson rescheduling status
     * @return stato
     */
    public Stato getStato() {
        return stato;
    }
    /**
     * Modify the status of the lesson rescheduling
     * @param stato: describes the status of a lesson rescheduling: "APPROVATO","RIFIUTATO","IN ATTESA"
     */
    public void setStato(Stato stato) {
        this.stato = stato;
    }
    /**
     * Get the id of a specific rescheduling lesson
     * @return idSpostamento
     */
    public int getIdSpost() {
        return idSpostamento;
    }

    /**
     * Set the id of a rescheduling lesson
     * @param id: id of a rescheduling lesson
     */
    public void setIdSpost(int id) {
        idSpostamento=id;
    }
    /**
     * Verify if conflicts between rescheduling lessons are present
     * @param altra: other rescheduling lesson
     * @return true o false
     */
    public boolean vaInConflittoCon(SpostamentoLezione altra) {
        if (this.getNuovoGiorno()!=altra.getNuovoGiorno()) {
            return false;
        }
        return this.nuovoOrarioIniziale.isBefore(altra.getOrarioFinale()) && altra.getOrarioFinale().isBefore(this.nuovoOrarioFinale);
    }
    /**
     * Restituisce l'aula per confrontare il conflitto tra due lezioni
     * @return aula
     */
    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }
    /**
     * Restituisce il nuovo orario iniziale
     * @return nuovoOrarioIniziale
     */
    public LocalTime getOrarioIniziale() {
        return nuovoOrarioIniziale;
    }
    /**
     * Restituisce l'orario finale dello spostamento
     * @return nuovoOrarioFinale
     */
    public LocalTime getOrarioFinale() {
        return nuovoOrarioFinale;
    }
    /**
     * Restituisce il nuovo giorno per lo spostamento
     * @return nuovoGiorno
     */
    public GiornoSettimana getNuovoGiorno() {
        return nuovoGiorno;
    }
    @Override
    public String toString() {
        return "SpostamentoLezione [idSpostamento=" + idSpostamento + ", orarioIniziale=" + nuovoOrarioIniziale
                + ", giornoIniziale=" + nuovoGiorno + ", giornoProposto=" + nuovoGiorno + ", orarioProposto="
                + nuovoOrarioFinale + ", stato=" + stato + ", aula=" + aula + "]";
    }
    /**
     * Ottiene la lezione inclusa nello spostamento
     * @return l
     */
    public Lezione getLezione() {
        return l;
    }
    public void setLezione(Lezione l) {
        this.l=l;
    }
    public void setNuovoGiorno(GiornoSettimana nuovoGiorno) {
        this.nuovoGiorno=nuovoGiorno;
    }
    public void setOraInizio(LocalTime oraInizio) {
        this.nuovoOrarioIniziale=oraInizio;
    }
    public void setOraFine(LocalTime oraFine) {
        this.nuovoOrarioFinale=oraFine;
    }
    public Responsabile getR() {
        return r;
    }
    public void setR(Responsabile r) {
        this.r = r;
    }

}
