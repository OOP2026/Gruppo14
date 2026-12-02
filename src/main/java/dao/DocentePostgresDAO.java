package dao;

import model.Docente;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * An interface class used to recover information in the relation {@code Docente}
 */
public interface DocentePostgresDAO {
    public boolean inserisciDocente(int id,String nome,String cognome,String email,String login,String password);
    public List<Docente>leggiTuttiIDocenti();
    public Docente cercaPerId(int id_docente);
}
