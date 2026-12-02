package dao;

import model.Utente;

@SuppressWarnings({"java:s107","all"})
/**
 * Interface class used to recover and verify the information in the relation {@code Utente}
 */
public interface UtentePostgresDAO {
  public String verificaCredenziali(String email,String login,String password);
  public Utente trovaUtenteNelDB(String emailInserita);
  public Utente cercaInTabella(String ruolo,String email);
}
