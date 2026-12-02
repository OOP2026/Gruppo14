package implementazionedao;

import dao.OrarioPostgresDAO;
import database_connection.ConnessioneDB;
import model.AnnoCorso;
import model.Orario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
@SuppressWarnings({"java:s107","all"})
public class OrarioPostgresDAOImpl implements OrarioPostgresDAO {
    private Connection connection;
    public OrarioPostgresDAOImpl(){
        connection=ConnessioneDB.connect();
    }
    @Override
    public Orario cercaPerId(int id_orario){
        Orario o=null;
        String sql="SELECT anno "+"FROM orario "+"WHERE id_orario=?";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id_orario);
        try(ResultSet rs=ps.executeQuery()) {
            while (rs.next()) {
                AnnoCorso anno = AnnoCorso.valueOf(rs.getString("anno").toUpperCase());
                o = new Orario(anno);
            }
        }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return o;
    }
}
