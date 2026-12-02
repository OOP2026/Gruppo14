package gui;
import controller.Controller;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
@SuppressWarnings({"s107","all"})
/**
 * Class <b>DashboardFrame</b> used to show all section ({@code OrarioFrame},{@code SpostamentoLezioniFrame}
 */
public class DashboardFrame extends JFrame {
    private JButton btnOrario;
    private JButton btnSpostamenti;
    private JButton btnResponsabile;
    private JButton btnIndietro;
    private Controller controller;
    private GridBagConstraints gbc;
    public DashboardFrame(Controller controller,String email){
        this.controller=controller;
        btnOrario=new JButton("Orario Lezioni");
        btnOrario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                OrarioFrame orarioFrame=new OrarioFrame(controller,email);
                orarioFrame.setVisible(true);
                dispose();
            }
        });
        btnSpostamenti=new JButton("Spostamento Lezioni");
        btnSpostamenti.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SpostamentoLezioniFrame spostamentoFrame=new SpostamentoLezioniFrame(controller,email);
                spostamentoFrame.setVisible(true);
                dispose();
            }
        });
        btnIndietro=new JButton("Indietro");
        btnIndietro.addActionListener(e->{
            LoginFrame logFrame=new LoginFrame(controller);
            logFrame.setVisible(true);
            dispose();
        });
        setLayout(new GridBagLayout());
        gbc=new GridBagConstraints();
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(btnOrario,gbc);
        gbc.gridx=0;
        gbc.gridy=1;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(btnSpostamenti,gbc);
        gbc.gridx=0;
        gbc.gridy=5;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(btnIndietro,gbc);
        setTitle("Dashboard");
        setSize(300,150);
        inizializzaInterfaccia(email);
    }

    /**
     * Method used to define the GUI based to logged user
     * @param email
     */
    public void inizializzaInterfaccia(String email){
        String ruolo=controller.getRuoloUtenteLoggato(email);
        if(ruolo.equals("Studente")){
            btnOrario.setVisible(true);
            btnIndietro.setVisible(true);
            btnSpostamenti.setVisible(true);
        }
        else if(ruolo.equals("Docente") || ruolo.equals("Responsabile")){
            btnOrario.setVisible(true);
            btnIndietro.setVisible(true);
            btnSpostamenti.setVisible(true);
        }
    }
}
