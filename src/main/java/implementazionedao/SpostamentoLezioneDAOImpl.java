package implementazionedao;
import dao.*;
import database_connection.ConnessioneDB;
import model.GiornoSettimana;
import model.Lezione;
import model.SpostamentoLezione;
import model.Stato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings({"java:s107","all"})
public class SpostamentoLezioneDAOImpl implements SpostamentoLezioniDAO{
    private Connection conn;
    public SpostamentoLezioneDAOImpl(){
        conn=ConnessioneDB.connect();
    }

    /**
     * Recovers all rescheduling lessons with state IN_ATTESA
     * @return spostamenti
     */
    @Override
    public List<SpostamentoLezione>leggiTuttiGliSpostamentiInAttesa(){
        List<SpostamentoLezione>spostamenti=new ArrayList<>();
        SpostamentoLezione s=null;
        LezioniPostgresDAO lezioniDAO=new LezioniPostgresDAOImpl();
        String sql="SELECT s.id_spostamento,s.orario_iniziale,s.orario_finale,s.giorno_proposto,s.stato,i.nome_insegnamento,l.id_lezione "+
                "FROM spostamento_lezione AS s JOIN lezione l ON s.id_lezione=l.id_lezione JOIN insegnamento i ON l.id_insegnamento=i.id_insegnamento "+
                "WHERE s.stato='IN_ATTESA'";
        try(Connection conn= ConnessioneDB.connect();
            PreparedStatement ps= conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){
            while(rs.next()){
                int id_spost=rs.getInt("id_spostamento");
                int id_lez=rs.getInt("id_lezione");
                Lezione l=null;
                if(!rs.wasNull()&&id_lez>0){
                l=lezioniDAO.cercaPerId(id_lez);
                }
                LocalTime ora_iniziale=rs.getTime("orario_iniziale").toLocalTime();
                LocalTime ora_finale=rs.getTime("orario_finale").toLocalTime();
                GiornoSettimana giorno_prop=GiornoSettimana.valueOf(rs.getString("giorno_proposto").toUpperCase());
                Stato stato= Stato.valueOf(rs.getString("stato").toUpperCase());
                String nome_ins=rs.getString("nome_insegnamento");
                s=new SpostamentoLezione(id_spost,l,ora_iniziale,giorno_prop,ora_finale);
                spostamenti.add(s);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return spostamenti;
    }
}
