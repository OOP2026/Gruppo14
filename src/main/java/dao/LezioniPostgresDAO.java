package dao;

import model.Lezione;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * Interface class used to recover information in the relation {@code Lezione}
 */
public interface LezioniPostgresDAO {
    public List<Lezione> leggiTutteLeLezioni();
    public Lezione cercaPerId(int id);
}
