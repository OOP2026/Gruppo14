package controller;
import dao.*;
import implementazionedao.*;
import model.Insegnamento;
import model.Lezione;
import model.SpostamentoLezione;
import model.Utente;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * Class Controller to coordinate all other BCED components
 */
public class Controller {
   private Utente u;
   private UtentePostgresDAO utenteDAO;
   private StudentePostgresDAO studenteDAO;
   private DocentePostgresDAO docenteDAO;
   private ResponsabilePostgresDAO responsabileDAO;
   private LezioniPostgresDAO orarioDAO;
   private InsegnamentoPostgresDAO insegnamentoDAO;
   private SpostamentoLezioniDAO spostamentoDAO;

    @SuppressWarnings({"java:S107","all"})
    /**
     * Constructor Controller to instantiate DAO objects
     */
    public Controller(){
        utenteDAO=new UtentePostgresDAOImpl();
        studenteDAO=new StudentePostgresDAOImpl();
        docenteDAO=new DocentePostgresDAOImpl();
        responsabileDAO=new ResponsabilePostgresDAOImpl();
        orarioDAO=new LezioniPostgresDAOImpl();
        insegnamentoDAO=new InsegnamentoPostgresDAOImpl();
        spostamentoDAO=new SpostamentoLezioneDAOImpl();
    }

    public void setUtente(Utente u) {
        this.u = u;
    }

    public void setEmail(String email){
        if(u!=null) {
            u.setEmail(email);
        }
    }
    public void setPassword(String password){
        if(u!=null){
            u.setPassword(password);
        }
    }
    public void setLogin(String login){
        if(u!=null) {
            u.setLogin(login);
        }
    }

    /**
     * Method {@code effettuaLogin} to verify the credentials and type of user ({@code Responsabile},{@code Docente} and {@code Studente}
     * @param email
     * @param login
     * @param password
     * @return true if the credentials are valid, else false
     */
    public boolean effettuaLogin(String email,String login,String password){
    String ruolo=utenteDAO.verificaCredenziali(email,login,password);
    if(ruolo!=null){
        System.out.println("Utente autenticato come: "+ruolo);
        return true;
    }
    return false;
}

    /**
     * Method {@code registraNuovoUtente} to verify if the user is recordable to the platform
     * @param id
     * @param nome
     * @param cognome
     * @param email
     * @param login
     * @param password
     * @param ruolo
     * @return true or false
     */
    public boolean registraNuovoUtente(int id,String nome,String cognome,String email,String login,String password,String ruolo){
       u=new Utente(nome,cognome,email,login,password);
       u.setEmail(email);
       u.setLogin(login);
       u.setPassword(password);
        switch(ruolo){
            case "Studente":
                return studenteDAO.inserisciStudente(id,nome,cognome,email,login,password);
            case "Docente":
                return docenteDAO.inserisciDocente(id,nome,cognome,email,login,password);
            case "Responsabile":
                return responsabileDAO.inserisciResponsabile(id,nome,cognome,email,login,password);
            default:
                return false;
        }
}

    /**
     * Gets all the lessons of the timetable
     * @return datiTabella
     */
    public Object[][]getOrarioLezioni(){
    List<Lezione>listaLezioni=orarioDAO.leggiTutteLeLezioni();
    if(listaLezioni==null || listaLezioni.isEmpty()){
        return new Object[0][0];
    }
    Object[][]datiTabella=new Object[listaLezioni.size()][6];
    for(int i=0;i<listaLezioni.size();i++){
        Lezione l=listaLezioni.get(i);
        datiTabella[i][0]=l.getGiorno();
        datiTabella[i][1]=l.getOraInizio();
        datiTabella[i][2]=l.getOraFine();
        datiTabella[i][3]=l.getInsegnamento();
        datiTabella[i][4]=l.getDocente();
        datiTabella[i][5]=l.getAula();
    }
    return datiTabella;
}

    /**
     * Gets all the rescheduling lessons
     * @return listaSpostamenti
     */
    public Object[][]getSpostamenti(){
        List<SpostamentoLezione>listaSpostamenti=spostamentoDAO.leggiTuttiGliSpostamentiInAttesa();
        if(listaSpostamenti==null || listaSpostamenti.isEmpty()){
            return new Object[0][0];
        }
        Object[][]datiTabella=new Object[listaSpostamenti.size()][7];
        for(int i=0;i<listaSpostamenti.size();i++){
            SpostamentoLezione s=listaSpostamenti.get(i);
            datiTabella[i][0]=s.getAula();
            datiTabella[i][1]=s.getNuovoGiorno();
            datiTabella[i][2]=s.getOrarioIniziale();
            datiTabella[i][3]=s.getOrarioFinale();
            datiTabella[i][4]=s.getLezione().getInsegnamento();
            datiTabella[i][5]=s.getLezione().getInsegnamento().getDocente();
            datiTabella[i][6]=s.getStato();
        }
        return datiTabella;
}

    /**
     * Gets the rule of user
     * @param email
     * @return the type of user
     */
    public String getRuoloUtenteLoggato(String email){
        Utente u=utenteDAO.trovaUtenteNelDB(email);
        return u.identificaUtente();
}

    /**
     * Gets names of all courses
     * @return names of all courses
     */
    public List<String>getNomiInsegnamenti(){
        return insegnamentoDAO.getTuttiINomi();
}
    public List<Insegnamento> getInsegnamenti(){return insegnamentoDAO.recuperaTuttiGliInsegnamenti();};
}
