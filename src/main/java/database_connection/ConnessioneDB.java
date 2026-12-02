package database_connection;
import java.sql.*;
@SuppressWarnings({"java:S107","all"})
/**
 * Connection class to the database through the library java.sql.
 */
public class ConnessioneDB {
    static String url="jdbc:postgresql://localhost:5432/Progetto";
    static String user="postgres";
    static String password="Matteogen_005";
   public static void main(String[]args) {//NOSONAR
        ConnessioneDB.connect();
    }
    /**
     * Method used to connect to the database
     */
    public static Connection connect() {
        Connection con=null;
        try{
            con=DriverManager.getConnection(url, user, password);
            System.out.println("Connessione riuscita al database");
        }catch (SQLException e) {
            System.err.println("Errore di connessione: " + e.getErrorCode());
            System.out.println("Stato di connessione: " + e.getSQLState());
            return null;
        }
        return con;
    }
}

