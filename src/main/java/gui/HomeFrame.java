package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import controller.*;
@SuppressWarnings({"s107","all"})
/**
 * Class HomeFrame is the home of the platform
 */
public class HomeFrame extends JFrame {
         private Controller controller;
         private JButton btnApriLogin;
         public HomeFrame(Controller controller){
            this.controller=controller;
            setTitle("Home - Dashboard");
            setSize(300,150);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(null);
            btnApriLogin=new JButton("Vai a login");
            btnApriLogin.setBounds(550,400,500,150);
            add(btnApriLogin);
            btnApriLogin.addActionListener(e->{
               LoginFrame logFrame=new LoginFrame(controller);
               logFrame.setVisible(true);
            });
         }
}
