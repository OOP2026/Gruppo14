package dao;

import model.Responsabile;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * Interface class used to recover information in the relation {@Responsabile}
 */
public interface ResponsabilePostgresDAO {
    public boolean inserisciResponsabile(int id,String nome,String cognome,String email,String login,String password);
    public List<Responsabile> leggiTuttiIResponsabili();
    public Responsabile cercaPerId(int id_responsabile);
}
