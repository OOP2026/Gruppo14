package implementazionedao;

import dao.DocentePostgresDAO;
import dao.InsegnamentoPostgresDAO;
import database_connection.ConnessioneDB;
import model.Docente;
import model.Insegnamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings({"java:s107","all"})
public class InsegnamentoPostgresDAOImpl implements InsegnamentoPostgresDAO {
    private Connection conn;

    public InsegnamentoPostgresDAOImpl() {
        conn = ConnessioneDB.connect();
    }

    /**
     * Recovers all courses
     * @return listaInsegnamenti
     */
    public List<Insegnamento> recuperaTuttiGliInsegnamenti() {
        List<Insegnamento> listaInsegnamenti=new ArrayList<>();
        DocentePostgresDAO docenteDAO=new DocentePostgresDAOImpl();
        String sql = "SELECT nome_insegnamento,data_inizio,data_fine,id_docente,cfu "+"FROM insegnamento";
        try (Connection con = ConnessioneDB.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String nomeInsegnamento = rs.getString("nome_insegnamento");
                LocalDate data_iniziale = rs.getDate("data_inizio").toLocalDate();
                LocalDate data_finale = rs.getDate("data_fine").toLocalDate();
                int id_docente=rs.getInt("id_docente");
                Docente d=null;
                if(!rs.wasNull() && id_docente>0){
                    d=docenteDAO.cercaPerId(id_docente);
                }
                int cfu=rs.getInt("cfu");
                Insegnamento i=new Insegnamento(nomeInsegnamento,data_iniziale,data_finale,d,cfu);
                listaInsegnamenti.add(i);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaInsegnamenti;
    }

    public Insegnamento cercaPerId(int id_ins) {
        Insegnamento i = null;
        DocentePostgresDAO docenteDAO = new DocentePostgresDAOImpl();
        String sql = "SELECT nome_insegnamento,data_inizio,data_fine,cfu,id_docente " + "FROM insegnamento " + "WHERE id_insegnamento=?";
        try (Connection conn = ConnessioneDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id_ins);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String nome_ins = rs.getString("nome_insegnamento");
                    LocalDate data_inizio = rs.getDate("data_inizio").toLocalDate();
                    LocalDate data_fine = rs.getDate("data_fine").toLocalDate();
                    int cfu = rs.getInt("cfu");
                    int id_docente = rs.getInt("id_docente");
                    Docente d = null;
                    if (!rs.wasNull() && id_docente > 0) {
                        d = docenteDAO.cercaPerId(id_docente);
                    }
                    i = new Insegnamento(nome_ins, data_inizio, data_fine, d, cfu);
                }
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    /**
     * Recovers all names of all courses
     * @return nomiInsegnamenti
     */
    @Override
    public List<String> getTuttiINomi(){
        List<String>nomiInsegnamenti=new ArrayList<String>();
        String sql="SELECT nome_insegnamento "+"FROM insegnamento";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql);
        ResultSet rs=ps.executeQuery()){
            while(rs.next()){
                nomiInsegnamenti.add(rs.getString("nome_insegnamento"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return nomiInsegnamenti;
    }
}
