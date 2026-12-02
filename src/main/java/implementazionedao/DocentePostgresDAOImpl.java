package implementazionedao;
import database_connection.ConnessioneDB;
import dao.DocentePostgresDAO;
import model.Docente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings({"java:s107","all"})
/**
 * Implementation class of {@code DocenteDAO}
 */
public class DocentePostgresDAOImpl implements DocentePostgresDAO {
    private Connection conn;
    public DocentePostgresDAOImpl(){
        conn=ConnessioneDB.connect();
    }

    /**
     * Enters a teacher in relation {@code Docente}
     * @param id_docente
     * @param nome
     * @param cognome
     * @param email
     * @param login
     * @param password
     * @return
     */
    @Override
    public boolean inserisciDocente(int id_docente,String nome,String cognome,String email,String login,String password){
        String sql="INSERT INTO docente "+"VALUES(?,?,?,?,?,?)";
        try(PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id_docente);
            ps.setString(2,nome);
            ps.setString(3,cognome);
            ps.setString(4,email);
            ps.setString(5,login);
            ps.setString(6,password);
            int righeInserite=ps.executeUpdate();
            return righeInserite>0;
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Recovers all teachers from relation {@code Docente}
     * @return listaDocenti
     */
    public List<Docente> leggiTuttiIDocenti(){
        List<Docente>listaDocenti=new ArrayList<>();
        String sql="SELECT nome,cognome,email,login,password "+"FROM docente";
        try(Connection con=ConnessioneDB.connect();
        PreparedStatement ps=con.prepareStatement(sql);
        ResultSet rs=ps.executeQuery()){
            while(rs.next()){
                String nomeDocente=rs.getString("nome");
                String cognomeDocente=rs.getString("cognome");
                String emailDoc=rs.getString("email");
                String loginDoc=rs.getString("login");
                String passwordDoc=rs.getString("password");
                Docente d=new Docente(nomeDocente,cognomeDocente,emailDoc,loginDoc,passwordDoc);
                listaDocenti.add(d);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return listaDocenti;
    }

    /**
     * Recovers a single teacher based to {@code id_docente}
     * @param id_docente
     * @return d
     */
    @Override
    public Docente cercaPerId(int id_docente){
        Docente d=null;
        String sql="SELECT nome,cognome,email,login,password "+"FROM docente "+"WHERE id_docente=?";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id_docente);
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()) {
                    String nome = rs.getString("nome");
                    String cognome = rs.getString("cognome");
                    String email = rs.getString("email");
                    String login = rs.getString("login");
                    String password = rs.getString("password");
                    d=new Docente(nome,cognome,email,login,password);
                }
                }
        }catch(SQLException e){
           e.printStackTrace();
        }
        return d;
    }
}
