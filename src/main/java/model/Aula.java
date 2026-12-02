package model;
@SuppressWarnings({"java:S107","all"})
public class Aula {
    /**
     * class {@code Aula}
     */
    private String nomeAula;
    private Lezione lezioneOspitata;

    /**
     * Constructor of {@code Aula}:
     * @param nomeAula: describes name of a classroom
     */
    public Aula(String nomeAula) {
        this.nomeAula = nomeAula;
        this.lezioneOspitata = null; // Di default l'aula non ospita alcuna lezione
    }

    /**
     * Get the name of the classroom
     * @return nomeAula
     */
    public String getNomeAula() {
        return nomeAula;
    }
    /**
     * Set new name to a classroom
     * @param nomeAula: describes name of a classroom
     */
    public void setNomeAula(String nomeAula) {
        this.nomeAula = nomeAula;
    }

    /**
     * Get the lesson name in a classroom
     * @return lezioneOspitata
     */
    public Lezione getLezioneOspitata() {
        return lezioneOspitata;
    }


    /**
     * Set up new name to a lesson in a classroom
     * @param lezione:
     */
    public void setLezioneOspitata(Lezione lezione) {
        this.lezioneOspitata = lezione;
    }

    /**
     * Verify if the classroom is empty
     * @return true o false
     */
    public boolean isLibera() {
        return this.lezioneOspitata==null;
    }
    /**
     * toString method used to convert an object to a String
     */
    @Override
    public String toString() {
        return "Aula [nomeAula=" + nomeAula + ", lezioneOspitata=" + lezioneOspitata + "]";
    }

}
