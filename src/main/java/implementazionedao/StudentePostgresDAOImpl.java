package implementazionedao;
import database_connection.ConnessioneDB;
import dao.StudentePostgresDAO;
import java.sql.*;
@SuppressWarnings({"java:s107","all"})
public class StudentePostgresDAOImpl implements StudentePostgresDAO {
    private Connection conn;
    public StudentePostgresDAOImpl(){
    conn=ConnessioneDB.connect();
    }
    @Override
    public boolean inserisciStudente(int id_studente,String nome,String cognome,String email,String login,String password){
    String sql="INSERT INTO studente "+"VALUES(?,?,?,?,?,?)";
    try(PreparedStatement ps=conn.prepareStatement(sql)){
    ps.setInt(1,id_studente);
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
}
