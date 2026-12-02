package implementazionedao;
import database_connection.ConnessioneDB;
import dao.UtentePostgresDAO;
import model.Utente;

import java.sql.*;
@SuppressWarnings({"java:s107","all"})
public class UtentePostgresDAOImpl implements UtentePostgresDAO {
    private Connection connection;

    public UtentePostgresDAOImpl() {
        connection = ConnessioneDB.connect();
    }

    /**
     * Verify the credentials of a generic user
     * @param email
     * @param login
     * @param password
     * @return
     */
    @Override
    public String verificaCredenziali(String email, String login, String password) {
        String sql = "SELECT 'Studente' AS Ruolo FROM studente WHERE email=? AND login=? AND password=? " + "UNION " + "SELECT 'Docente' AS Ruolo FROM docente WHERE email=? AND login=? AND password=? " + "UNION " + "SELECT 'Responsabile' AS Ruolo FROM responsabile WHERE email=? AND login=? AND password=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (int i = 1; i <= 9; i += 3) {
                ps.setString(i, email);
                ps.setString(i + 1, login);
                ps.setString(i + 2, password);
            }
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("Ruolo");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Search a user while his email corresponding to the email passed as parameter
     * @param email
     * @return u
     */
    @Override
    public Utente trovaUtenteNelDB(String email) {
        Utente u = cercaInTabella("studente", email);
        if (u != null)
            return u;
        u = cercaInTabella("docente", email);
        if (u != null)
            return u;
        u = cercaInTabella("responsabile", email);
        if(u!=null)
            return u;
        return u;
    }

    /**
     * Search a generic user passing as parameter also the name of table
     * @param nomeTabella
     * @param email
     * @return
     */
    @Override
    public Utente cercaInTabella(String nomeTabella,String email){
        String sql="SELECT nome,cognome,email,login,password FROM "+nomeTabella+" WHERE email=?";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,email);
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()){
                    return new Utente(rs.getString("nome"),rs.getString("cognome"),rs.getString("email"),rs.getString("login"),rs.getString("password"));
                }
            }
        }catch(SQLException e){
            System.err.println("Errore durante la ricerca della tabella "+nomeTabella);
        }
        return null;
    }
}
