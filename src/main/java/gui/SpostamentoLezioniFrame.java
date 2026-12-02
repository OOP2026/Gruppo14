package gui;
import controller.Controller;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.*;
@SuppressWarnings({"java:s107","all"})
/**
 * Is a frame containing all the lessons in state IN_ATTESA
 */
public class SpostamentoLezioniFrame extends JFrame {
    private final JComboBox<String> comboGiorni;
    private final JComboBox<String> comboOrario;
    private final JComboBox<String> comboMateria;
    private DefaultTableModel tableModel;
    private JTable tabellaSpostamenti;
    private JButton btnConferma;
    private JLabel labelGiorno;
    private JLabel labelOrario;
    private JLabel labelMateria;
    private JButton btnIndietro;
    private Controller c;

    /**
     * Constructor of class SpostamentoLezioniFrame
     * @param c
     * @param email
     */
    public SpostamentoLezioniFrame(Controller c,String email){
        this.c=c;
        btnIndietro = new JButton("Indietro");
        setTitle("Spostamento Lezioni");
        setSize(35,250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        String[]giorniSettimana={"LUNEDI","MARTEDI","MERCOLEDI","GIOVEDI","VENERDI"};
        comboGiorni=new JComboBox<>(giorniSettimana);
        comboGiorni.setBounds(100,100,100,25);
        labelGiorno = new JLabel("Selezione giorno settimana:");
        labelOrario = new JLabel("Selezione fascia oraria:");
        labelMateria=new JLabel("Selezione materia");
        String[]colonne={"Aula","Giorno","Ora inizio","Ora finale","Materia","Docente","Stato"};
        tableModel=new DefaultTableModel(colonne,0){
            @Override
            public boolean isCellEditable(int row,int column){return false;}
        };
        tabellaSpostamenti=new JTable(tableModel);
        JScrollPane scrollPane=new JScrollPane(tabellaSpostamenti);
        tableModel.setRowCount(0);
        Object[][]datiDalDB=c.getSpostamenti();
        if(datiDalDB!=null){
            for(Object[]riga:datiDalDB){
                tableModel.addRow(riga);
            }
        }
        adattaLarghezzaColonne(tabellaSpostamenti);
        List<String>listaNomi=c.getNomiInsegnamenti();
        comboMateria=new JComboBox<String>(listaNomi.toArray(new String[0]));
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(labelGiorno, gbc);
        gbc.gridx=0;
        gbc.gridy=1;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(labelOrario, gbc);
        gbc.gridx=0;
        gbc.gridy=2;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(labelMateria,gbc);
        gbc.gridx=1;
        gbc.gridy=0;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(comboGiorni, gbc);
        String[]fasceOrarie={"08:30-10:00","10:00-11:30","11:30-13:00","14:00-16:00","16:00-18:00"};
        comboOrario=new JComboBox<>(fasceOrarie);
        comboOrario.setBounds(100,100,100,25);
        gbc.gridx=1;
        gbc.gridy=1;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(comboOrario, gbc);
        gbc.gridx=1;
        gbc.gridy=2;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(comboMateria,gbc);
         btnConferma = new JButton("Conferma");
        btnConferma.setBounds(100,140,120,30);
        gbc.gridx=1;
        gbc.gridy=3;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(btnConferma, gbc);
        gbc.gridx=2;
        gbc.gridy=3;
        add(btnIndietro, gbc);
        gbc.gridx=2;
        gbc.gridy=6;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(scrollPane,gbc);
        btnConferma.addActionListener(e -> {
            String giornoScelto=(String)comboGiorni.getSelectedItem();
            String orarioScelto=(String)comboOrario.getSelectedItem();
        });
        btnIndietro.addActionListener(e->{
            DashboardFrame dashFrame=new DashboardFrame(c,email);
            dashFrame.setVisible(true);
            dispose();
        });
        inizializzaInterfaccia(email);
    }

    /**
     * Defines the interface based to the logged user
     * @param email
     */
    public void inizializzaInterfaccia(String email){
        String ruolo=c.getRuoloUtenteLoggato(email);
        if(ruolo.equals("Docente")){
            comboGiorni.setVisible(true);
            comboOrario.setVisible(true);
            labelOrario.setVisible(true);
            labelGiorno.setVisible(true);
            btnConferma.setVisible(true);

        }
        else if(ruolo.equals("Studente") || ruolo.equals("Responsabile")){
            comboGiorni.setVisible(false);
            comboOrario.setVisible(false);
            labelOrario.setVisible(false);
            labelGiorno.setVisible(false);
            btnConferma.setVisible(false);
            comboMateria.setVisible(false);

        }
    }

    /**
     * Adapts the width of the columns
     * @param table
     */
    public void adattaLarghezzaColonne(JTable table){
        for(int column=0;column<table.getColumnCount();column++){
            int preferredWidth=100;
            for(int row=0;row<table.getRowCount();row++) {
                TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                Component c = table.prepareRenderer(cellRenderer, row, column);
                preferredWidth = Math.max(preferredWidth, c.getPreferredSize().width + table.getIntercellSpacing().width);
            }
            table.getColumnModel().getColumn(column).setPreferredWidth(preferredWidth+10);
        }
    }
}
