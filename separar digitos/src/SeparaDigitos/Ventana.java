package SeparaDigitos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ventana extends JFrame implements ActionListener {
    private JLabel numero, digito1, digito2;
    private JTextField campoNumero, campo1, campo2;
    private JButton botonSeparar, botonBorrar;    
    private JPanel p1, p2, p3, p4, p5;
    
    public Ventana() {
        super("Separador");
        this.setSize(300, 200);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        Container c = getContentPane();
        
        numero = new JLabel("Número");
        campoNumero = new JTextField(4);
        p1 = new JPanel(new FlowLayout());
        p1.add(numero);
        p1.add(campoNumero);
        
        digito1 = new JLabel("Dígito 1");
        campo1 = new JTextField(4);
        p2 = new JPanel(new FlowLayout());
        p2.add(digito1);
        p2.add(campo1);
        
        digito2 = new JLabel("Dígito 2");
        campo2 = new JTextField(4);
        p3 = new JPanel(new FlowLayout());
        p3.add(digito2);
        p3.add(campo2);
        
        botonSeparar = new JButton("Separar");
        botonBorrar = new JButton("Borrar");
        p4 = new JPanel(new FlowLayout());
        p4.add(botonSeparar);
        p4.add(botonBorrar);
        
        p5 = new JPanel(new GridLayout(4,1));
        p5.add(p1);
        p5.add(p2);
        p5.add(p3);
        p5.add(p4);
        
        c.add(p5);
        
        campoNumero.addActionListener(this);
        campo1.addActionListener(this);
        campo2.addActionListener(this);
        botonSeparar.addActionListener(this);
        botonBorrar.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==campoNumero){
            botonSeparar.requestFocus();
        }
        else if(e.getSource()==campo1){
            botonSeparar.requestFocus();
        }
        else if(e.getSource()==campo2){
            botonSeparar.requestFocus();
        }
        else if(e.getSource()==botonSeparar){
            try{
                int n = Integer.parseInt(campoNumero.getText());
                if(n>=0 && n<100){
                    int decena = n / 10;
                    int unidades = n % 10;
                    campo1.setText(""+decena);
                    campo2.setText(""+unidades);
                }
                else{
                    JOptionPane.showMessageDialog(this, "El número debe ser positivo y tener 2 dígitos");
                    campoNumero.requestFocus();
                }
            }
            catch (NumberFormatException f){
                JOptionPane.showMessageDialog(this, "Debe escribir un número");
                campoNumero.requestFocus();
            }
        }
        else if(e.getSource()==botonBorrar){
            campoNumero.setText("");
            campo1.setText("");
            campo2.setText("");
            campoNumero.requestFocus();
        }
    }
}
