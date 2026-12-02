package implementazionedao;

import dao.AulaPostgresDAO;
import database_connection.ConnessioneDB;
import model.Aula;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * Implementation class of interface {@code AulaDAO}
 */
public class AulaPostgresDAOImpl implements AulaPostgresDAO {
    private Connection conn;

    /**
     * Construct used to connect to the database
     */
    public AulaPostgresDAOImpl(){conn= ConnessioneDB.connect();}

    /**
     * Recovers all the classrooms in the relation
     * @return listaAule
     */
    @Override
    public List<Aula> recuperaTutteLeAule(){
        List<Aula>listaAule=new ArrayList<>();
        String sql="SELECT nome_aula "+"FROM aula";
        try(Connection con=ConnessioneDB.connect();
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){
            while(rs.next()){
            String nome_aula=rs.getString("nome_aula");
            Aula a=new Aula(nome_aula);
            listaAule.add(a);

            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return listaAule;
    }

    /**
     * Recovers a classroom based to {@code id_aula}
     * @param id_aula
     * @return
     */
    @Override
    public Aula cercaPerId(int id_aula){
        Aula a=null;
        String sql="SELECT nome_aula "+"FROM aula "+"WHERE id_aula=?";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id_aula);
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()){
                    String nome_aula=rs.getString("nome_aula");
                    a=new Aula(nome_aula);
                }
            }
        }catch(SQLException e){
            System.err.println("Errore durante la ricerca dell'ID dell'aula "+id_aula);
        }
        return a;
    }
}
