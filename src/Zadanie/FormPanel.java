package Zadanie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormPanel extends JPanel {
    public FormPanel(){
        setLayout(new GridLayout(4,3));
        JTextField field = new JTextField();
        JCheckBox box = new JCheckBox("Akceptuje regularmin");
        JButton btn = new JButton("Zatwierdź");
        add(field);
        add(box);
        add(btn);

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int wiek = Integer.parseInt(field.getText());
                    if(wiek>=18 && box.isSelected()){
                        JOptionPane.showMessageDialog(null,"Weryfikacja poprwana");
                    } else {
                        JOptionPane.showMessageDialog(null,"Wymagany wiek 18+ i akaceptacja regulaminu");
                    }
                } catch (Exception b){
                    System.out.println(b);
                }
            }
        });
    }
}
