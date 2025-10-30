package Zadanie;

import javax.swing.*;

public class Form extends JFrame {
    public Form(){
        JPanel panel = new FormPanel();
        add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,400);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Form();
    }
}
