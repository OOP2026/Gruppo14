package dao;
@SuppressWarnings({"java:s107","all"})
/**
 * Interface class used to recover information in the relation {@code Studente}
 */
public interface StudentePostgresDAO {
    public boolean inserisciStudente(int id,String nome,String cognome,String email,String login,String password);
}
