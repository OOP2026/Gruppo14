package dao;

import model.Orario;
@SuppressWarnings({"java:s107","all"})
/**
 * Interface class used to recover id to obtain all the lessons in the relation {@code Orario}
 */
public interface OrarioPostgresDAO {
    public Orario cercaPerId(int id_orario);
}
