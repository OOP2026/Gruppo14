package implementazionedao;

import dao.*;
import database_connection.ConnessioneDB;
import model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings({"java:s107","all"})
public class LezioniPostgresDAOImpl implements LezioniPostgresDAO {
    private Connection connection;
    public LezioniPostgresDAOImpl(){
        connection=ConnessioneDB.connect();
    }
    public List<Lezione>leggiTutteLeLezioni(){
        List<Lezione>listaLezioni=new ArrayList<>();
        AulaPostgresDAO aulaDAO=new AulaPostgresDAOImpl();
        InsegnamentoPostgresDAO insegnamentoDAO=new InsegnamentoPostgresDAOImpl();
        ResponsabilePostgresDAO responsabileDAO=new ResponsabilePostgresDAOImpl();
        OrarioPostgresDAO orarioDAO=new OrarioPostgresDAOImpl();
        String sql="SELECT l.giorno,l.ora_inizio,l.ora_fine,a.nome_aula,i.id_insegnamento,i.nome_insegnamento,i.data_inizio,i.data_fine,i.cfu,d.nome AS nome_docente,d.cognome AS cognome_docente,d.email AS email_docente,d.login AS login_docente,d.password AS password_docente,o.anno AS anno_corso,r.id_responsabile,r.nome AS nome_responsabile,r.cognome AS cognome_responsabile,r.email AS email_responsabile,r.login AS login_responsabile,r.password AS password_responsabile,a.id_aula,o.id_orario "+"FROM lezione AS l JOIN aula a ON l.id_aula=a.id_aula JOIN insegnamento i ON l.id_insegnamento=i.id_insegnamento JOIN orario o ON l.id_orario=o.id_orario JOIN responsabile r ON l.id_responsabile=r.id_responsabile JOIN docente d ON i.id_docente=d.id_docente";
        try(Connection con=ConnessioneDB.connect();
            PreparedStatement ps= connection.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){
            while(rs.next()) {
                GiornoSettimana giorno = GiornoSettimana.valueOf(rs.getString("giorno").toUpperCase());
                LocalTime ora_iniziale = rs.getTime("ora_inizio").toLocalTime();
                LocalTime ora_finale = rs.getTime("ora_fine").toLocalTime();
                int id_ins=rs.getInt("id_insegnamento");
                Insegnamento i=null;
                if(!rs.wasNull() && id_ins>0){
                    i=insegnamentoDAO.cercaPerId(id_ins);
                }
                int id_aula=rs.getInt("id_aula");
                Aula a=null;
                if(!rs.wasNull() && id_aula>0){
                    a=aulaDAO.cercaPerId(id_aula);
                }
                int id_resp=rs.getInt("id_responsabile");
                Responsabile r=null;
                if(!rs.wasNull() && id_resp>0){
                    r=responsabileDAO.cercaPerId(id_resp);
                }
                int id_orario=rs.getInt("id_orario");
                Orario o=null;
                if(!rs.wasNull() && id_orario>0){
                    o=orarioDAO.cercaPerId(id_orario);
                }
                Lezione l=new Lezione(giorno,ora_iniziale,ora_finale,i,a,r,o);
                listaLezioni.add(l);
            }
        }catch(SQLException e){
            System.err.println("Errore SQL durante la lettura delle lezioni: "+e.getMessage());
        }
        return listaLezioni;
    }
    @Override
    public Lezione cercaPerId(int id_lez){
        Lezione l=null;
        InsegnamentoPostgresDAO insegnamentoDAO=new InsegnamentoPostgresDAOImpl();
        AulaPostgresDAO aulaDAO=new AulaPostgresDAOImpl();
        ResponsabilePostgresDAO respDAO=new ResponsabilePostgresDAOImpl();
        OrarioPostgresDAO orarioDAO=new OrarioPostgresDAOImpl();
        String sql="SELECT giorno,ora_inizio,ora_fine,id_insegnamento,id_aula,id_responsabile,id_orario "+"FROM lezione "+"WHERE id_lezione=?";
        try(Connection conn=ConnessioneDB.connect();
        PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id_lez);
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()){
                    GiornoSettimana giorno=GiornoSettimana.valueOf(rs.getString("giorno"));
                    LocalTime ora_iniziale=rs.getTime("ora_inizio").toLocalTime();
                    LocalTime ora_finale=rs.getTime("ora_fine").toLocalTime();
                    int id_ins=rs.getInt("id_insegnamento");
                    Insegnamento i=null;
                    if(!rs.wasNull() && id_ins>0){
                        i=insegnamentoDAO.cercaPerId(id_ins);
                    }
                    int id_aula=rs.getInt("id_aula");
                    Aula a=null;
                    if(!rs.wasNull() && id_aula>0){
                        a=aulaDAO.cercaPerId(id_aula);
                    }
                    int id_resp=rs.getInt("id_responsabile");
                    Responsabile r=null;
                    if(!rs.wasNull() && id_resp>0){
                        r=respDAO.cercaPerId(id_resp);
                    }
                    int id_orario=rs.getInt("id_orario");
                    Orario o=null;
                    if(!rs.wasNull() && id_orario>0){
                        o=orarioDAO.cercaPerId(id_orario);
                    }
                    l=new Lezione(giorno,ora_iniziale,ora_finale,i,a,r,o);
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return l;
    }
}
