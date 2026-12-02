package dao;

import model.Insegnamento;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 *interface class used to recover information in the relation {@code Insegnamento}
 */
public interface InsegnamentoPostgresDAO {
    public List<Insegnamento>recuperaTuttiGliInsegnamenti();
    public Insegnamento cercaPerId(int id_insegnamento);
    public List<String> getTuttiINomi();
}
