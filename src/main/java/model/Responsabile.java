package model;
import java.util.*;
import java.time.*;
import java.util.logging.*;
@SuppressWarnings({"java:S107","all"})
/**
 * Class {@code Responsabile} used to describe an admin of the lessons
 */
public class Responsabile extends Utente {
    ArrayList<SpostamentoLezione> spostamenti=new ArrayList<>();
    private static final Logger LOGGER = Logger.getLogger(Responsabile.class.getName());
    /**
     * Constructor of class Responsabile
     * @param nome:
     * @param cognome:
     * @param email:
     * @param login:
     * @param password:
     */
    public Responsabile(String nome,String cognome,String email,String login,String password) {
        super(nome,cognome,email,login,password);
    }
    /**
     * Modify the timetable adding a new lesson
     * @param o: the timetable
     * @param l: the lesson
     */
    public void aggiungiLezioneOrario(Orario o,Lezione l) {
        o.aggiungiLezione(l);
    }
    /**
     * Returns requests of all teachers
     * @return spostamenti
     */
    public List<SpostamentoLezione> visualizzaRichieste(){
        return spostamenti;
    }
    /**
     * The admin can approve the requests
     * @param s: object of class Spostamento Lezione
     */
    public void approvaRichiesta(SpostamentoLezione s) {
        if(s==null) {
            throw new IllegalArgumentException("Impossibile avere una richiesta nulla.");
        }
        if (s.getStato() ==Stato.IN_ATTESA) {
            s.setStato(Stato.APPROVATA);
            LOGGER.info("Lo spostamento " +s.getIdSpost() + " è stato approvato! ");
        } else {
            LOGGER.severe("Impossibile approvare: lo spostamento è già nello stato " + s.getStato());
        }
    }
    /**
     * Receives a new request
     * @param s:
     */
    public void riceviRichiesta(SpostamentoLezione s) {
        if(s!=null) {
            this.spostamenti.add(s);
            LOGGER.info("Spostamento" + s.getIdSpost() + " ricevuto con successo.");
        }
    }
    /**
     * Returns if conflicts are present
     */
    public void visualizzaConflitti() {
        LOGGER.info("\n--- VERIFICA CONFLITTI ---");
        boolean conflittiTrovati = false;

        // Confronta ogni richiesta con le successive per evitare doppioni
        for (int i = 0; i < spostamenti.size(); i++) {
            for (int j = i + 1; j < spostamenti.size(); j++) {
                SpostamentoLezione s1 = spostamenti.get(i);
                SpostamentoLezione s2 = spostamenti.get(j);

                if (s1.vaInConflittoCon(s2)) {
                    conflittiTrovati = true;
                    LOGGER.severe("CONFLITTO RILEVATO nell'aula " + s1.getAula() + ":");
                    LOGGER.info("  - Spostamento A: " + s1.getIdSpost() + " (" + s1.getNuovoGiorno() +s1.getOrarioIniziale()+ " -> " + s1.getNuovoGiorno() +s1.getOrarioFinale()+")");
                    LOGGER.info("  - Spostamento B: " + s2.getIdSpost() + " (" + s2.getNuovoGiorno() +s2.getOrarioIniziale()+ " -> " + s2.getNuovoGiorno() +s2.getOrarioFinale()+")");
                }
            }
        }

        if (!conflittiTrovati) {
            LOGGER.info("Nessun conflitto rilevato tra le richieste.");
        }
    }
    /**
     * The administrator can reject the request
     * @param s:
     */
    public void rifiutaRichiesta(SpostamentoLezione s) {
        if(s==null) {
            throw new IllegalArgumentException("Impossibile avere una richiesta nulla");
        }
        if(s.getStato()==Stato.IN_ATTESA) {
            s.setStato(Stato.RIFIUTATA);
            LOGGER.info("Lo spostamento "+s.getIdSpost()+" è stato rifiutato!");
        }
        else {
            LOGGER.info("Spostamento già rifiutato");
        }

    }
}

