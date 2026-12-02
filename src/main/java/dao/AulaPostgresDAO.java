package dao;

import model.Aula;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * An interface class used to declare methods to recover the data of the relation {@code Aula}
 */
public interface AulaPostgresDAO {
    public List<Aula> recuperaTutteLeAule();
    public Aula cercaPerId(int id_aula);
}
