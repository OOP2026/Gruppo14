package gui;
import controller.Controller;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.*;
@SuppressWarnings({"java:s107","all"})
/**
 * is a frame containing a timetable with all lessons
 */
public class OrarioFrame extends JFrame {
    private Controller controller;
    private DefaultTableModel tableModel;
    private JTable tabellaOrario;
    private JButton btnIndietro;

    /**
     * Constructor of class OrarioFrame
     * @param c
     * @param email
     */
    public OrarioFrame(Controller c,String email){
        controller=c;
        setTitle("Gestione Orario - Lezioni");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        String[]colonne={"Giorno","Ora iniziale","Ora finale","Materia","Docente","Aula"};
        tableModel=new DefaultTableModel(colonne,0){
            @Override
            public boolean isCellEditable(int row,int column){
                return false;
            }
        };
        tabellaOrario=new JTable(tableModel);
        btnIndietro=new JButton("Indietro");
        btnIndietro.addActionListener(e->{
            DashboardFrame dashFrame=new DashboardFrame(controller,email);
            dashFrame.setVisible(true);
            dispose();
        });
        JScrollPane scrollPane=new JScrollPane(tabellaOrario);
        add(scrollPane,BorderLayout.CENTER);
        add(btnIndietro,BorderLayout.SOUTH);
        tableModel.setRowCount(0);
        Object[][]datiDalDB=controller.getOrarioLezioni();
        if(datiDalDB!=null){
            for(Object[]riga:datiDalDB){
                tableModel.addRow(riga);
            }
        }
        adattaLarghezzaColonne(tabellaOrario);
    }

    /**
     *Adapts the width of the columns
     * @param table
     */
    public void adattaLarghezzaColonne(JTable table){
        for(int column=0;column<table.getColumnCount();column++){
            int preferredWidth=50;
            for(int row=0;row<table.getRowCount();row++) {
                TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                Component c = table.prepareRenderer(cellRenderer, row, column);
                preferredWidth = Math.max(preferredWidth, c.getPreferredSize().width + table.getIntercellSpacing().width);
            }
            table.getColumnModel().getColumn(column).setPreferredWidth(preferredWidth+10);
            }
        }

    }
