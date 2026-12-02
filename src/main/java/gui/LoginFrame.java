package gui;
import javax.swing.*;
import java.awt.*;
import controller.*;
@SuppressWarnings({"java:s107","all"})
/**
 * Class LoginFrame is the frame dedicated to the login
 */
public class LoginFrame extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JTextField txtLogin;
    private JButton buttonLogin;
    private Controller controller;
    private JButton btnIndietro;
    private GridBagConstraints gbc;
    private JLabel labelEmail;
    private JLabel labelPassword;
    private JLabel labelLogin;
    public LoginFrame(Controller controller){
        this.controller=controller;
        txtEmail=new JTextField(20);
        txtPassword=new JPasswordField(20);
        txtLogin=new JTextField(20);
        buttonLogin=new JButton("Accedi");
        btnIndietro=new JButton("Indietro");
        labelEmail=new JLabel("Email");
        labelPassword=new JLabel("Password");
        labelLogin=new JLabel("Login");
        buttonLogin.addActionListener(e-> {
            String email=txtEmail.getText().trim();
            String login=txtLogin.getText().trim();
            String password=new String(txtPassword.getPassword());
            if(email.isEmpty() || login.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(null,"Il campo non può essere vuoto","Errore",JOptionPane.ERROR_MESSAGE);
            }
            boolean loginRiuscito=controller.effettuaLogin(email,login,password);
            if(loginRiuscito){
                JOptionPane.showMessageDialog(LoginFrame.this,"Login effettuato con successo");
                DashboardFrame dashFrame=new DashboardFrame(controller,email);
                dashFrame.setVisible(true);
                dispose();
            }
            else{
                JOptionPane.showMessageDialog(LoginFrame.this,"Credenziali errate oppure utente non trovato","Errore!",JOptionPane.ERROR_MESSAGE);
            }
            }
        );
        btnIndietro.addActionListener(e->{
            HomeFrame home=new HomeFrame(controller);
            home.setVisible(true);
            dispose();
        });
        String email=txtEmail.getText().trim();
        String password=new String(txtPassword.getPassword()).trim();
        String login=txtLogin.getText().trim();
        controller.setEmail(email);
        controller.setPassword(password);
        controller.setLogin(login);
        setLayout(new GridBagLayout());
        gbc=new GridBagConstraints();
        gbc.insets=new Insets(5,5,5,5);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(labelEmail,gbc);
        gbc.gridx=1;
        gbc.gridy=0;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(txtEmail,gbc);
        gbc.gridx=0;
        gbc.gridy=1;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(labelLogin,gbc);
        gbc.gridx=1;
        gbc.gridy=1;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(txtLogin,gbc);
        gbc.gridx=0;
        gbc.gridy=2;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(labelPassword,gbc);
        gbc.gridx=1;
        gbc.gridy=2;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(txtPassword,gbc);
        gbc.gridx=1;
        gbc.gridy=3;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(buttonLogin,gbc);
        gbc.gridx=1;
        gbc.gridy=5;
        gbc.anchor=GridBagConstraints.LINE_END;
        add(btnIndietro,gbc);
        setTitle("Schermata di login");
        setSize(300,150);

    }
}
