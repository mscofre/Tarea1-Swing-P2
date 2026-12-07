/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareaswing;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class TareaSwing extends JFrame {

    public TareaSwing() {
        setTitle("Eventos Swing");
        setSize(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        //ActionListener en JComboBox (se dispara al cambiar de opción)
        JComboBox<String> combo = new JComboBox<>(new String[]{"Elige", "Uno", "Dos"});
        combo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("ActionListener -> Elegiste: " + combo.getSelectedItem());
            }
        });
        add(combo);

        //KeyListener con keyReleased (se dispara al soltar una tecla)
        JTextField texto = new JTextField(12);
        texto.addKeyListener(new KeyListener() {
            @Override
            public void keyReleased(KeyEvent e) {
                System.out.println("KeyListener -> Soltaste: " + e.getKeyChar());
            }
            @Override public void keyTyped(KeyEvent e) {}
            @Override public void keyPressed(KeyEvent e) {}
        });
        add(texto);

       //MouseListener con mouseEntered (se dispara al entrar el mouse a la etiqueta)
        JLabel etiqueta = new JLabel("Pasa el mouse aqui :D");
        etiqueta.addMouseListener(new MouseListener() {
            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("MouseListener -> Mouse entro en la etiqueta");
            }
            @Override public void mouseExited(MouseEvent e) {}
            @Override public void mouseClicked(MouseEvent e) {}
            @Override public void mousePressed(MouseEvent e) {}
            @Override public void mouseReleased(MouseEvent e) {}
        });
        add(etiqueta);

        //WindowListener (se dispara al minimizar la ventana)
        addWindowListener(new OyenteVentana());
    }

    public static void main(String[] args) {
        // SwingUtilities.invokeLater ejecuta la ventana en el hilo de interfaz de Swing
        SwingUtilities.invokeLater(() -> {
            new TareaSwing().setVisible(true);
        });
    }
}