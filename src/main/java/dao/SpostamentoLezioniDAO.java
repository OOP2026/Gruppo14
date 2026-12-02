package dao;

import model.SpostamentoLezione;

import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * Interface class used to recover information in the relation {@code SpostamentoLezioni}
 */
public interface SpostamentoLezioniDAO {
    public List<SpostamentoLezione> leggiTuttiGliSpostamentiInAttesa();
}
