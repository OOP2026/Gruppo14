package implementazionedao;

import dao.ResponsabilePostgresDAO;
import database_connection.ConnessioneDB;
import model.Responsabile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings({"java:s107","all"})
public class ResponsabilePostgresDAOImpl implements ResponsabilePostgresDAO {
    private Connection conn;
    public ResponsabilePostgresDAOImpl(){
        conn= ConnessioneDB.connect();
    }
    @Override
    public boolean inserisciResponsabile(int id_docente,String nome,String cognome,String email,String login,String password){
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
    public List<Responsabile>leggiTuttiIResponsabili(){
        List<Responsabile>listaResponsabili=new ArrayList<>();
        String sql="SELECT nome,cognome,email,login,password "+"FROM responsabile";
        try(Connection con=ConnessioneDB.connect();
        PreparedStatement ps=con.prepareStatement(sql);
        ResultSet rs=ps.executeQuery()){
            while(rs.next()){
                String nomeResp=rs.getString("nome");
                String cognomeResp=rs.getString("cognome");
                String emailResp=rs.getString("email");
                String loginResp=rs.getString("login");
                String passwordResp=rs.getString("password");
                Responsabile r=new Responsabile(nomeResp,cognomeResp,emailResp,loginResp,passwordResp);
                listaResponsabili.add(r);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return listaResponsabili;
    }
    public Responsabile cercaPerId(int id_resp){
        Responsabile r=null;
        String sql="SELECT nome,cognome,email,login,password "+"FROM responsabile "+"WHERE id_responsabile=?";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id_resp);
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()) {
                    String nome = rs.getString("nome");
                    String cognome = rs.getString("cognome");
                    String email = rs.getString("email");
                    String login = rs.getString("login");
                    String password = rs.getString("password");
                    r=new Responsabile(nome,cognome,email,login,password);
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return r;
            }
        }
