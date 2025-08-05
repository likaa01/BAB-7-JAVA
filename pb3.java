
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author dani9
 */
public class pb3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String[] nama = new String[3];

        nama[0] = JOptionPane.showInputDialog(null, "Nama :", "index ke-0", JOptionPane.INFORMATION_MESSAGE);
        nama[1] = JOptionPane.showInputDialog(null, "Nama :", "index ke-1", JOptionPane.INFORMATION_MESSAGE);
        nama[2] = JOptionPane.showInputDialog(null, "Nama :", "index ke-2", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(null, nama[0] + ", " + nama[1] + ", " + nama[2]);
    }
    }
    

