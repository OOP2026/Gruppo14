package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Test {
    public static void main(String[]args){
       Responsabile r=new Responsabile("Giuseppe","Esposito","giusespo70@responsabili.unina.it","GiuseppeEsp70","Josespo_70");
      Orario o1=new Orario(AnnoCorso.I);
      Docente d1=new Docente("Silvio","Barra","silviobarra@docenti.unina.it","SilvyBarra","Sylvbarr85");
        Aula a1=new Aula("A7");
      Insegnamento i1=new Insegnamento("Basi di Dati",LocalDate.of(2025,3,4),LocalDate.of(2027,1,7),d1,12);
      Lezione l1=new Lezione(GiornoSettimana.LUNEDI,LocalTime.of(8,45),LocalTime.of(10,30),i1,a1,r,o1);
      SpostamentoLezione s=new SpostamentoLezione(3456,l1,LocalTime.of(14,0),GiornoSettimana.MERCOLEDI,LocalTime.of(16,0));
       r.rifiutaRichiesta(s);
       System.out.println(r.visualizzaRichieste());
    }
}
