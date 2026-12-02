package gui;
import controller.*;

import javax.swing.*;
@SuppressWarnings({"java:s107","all"})
public class MainGUI {
    public static void main(String[]args){
        Controller c=new Controller();
        HomeFrame home=new HomeFrame(c);
        home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        home.setSize(300,150);
        home.setVisible(true);
    }
}
