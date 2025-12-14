/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto;
import java.io.File;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author mumir
 */
public class Proyecto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
           public static void main(String[] args) {
        File archivo= new File("prod.txt");
        Login login = new Login();
        Configuracion inicio = new Configuracion();
        
        if(archivo.exists()){// este sirve siempre que el txt prod ya exista
            login.Login();
            inicio.bienvenida();
            login.MenuLogin();
            
        }else{// esto solo sirve si el txt prod aun no existe
            login.Login();
            inicio.startMenu();
            inicio.bienvenida();
            login.MenuLogin();
        }
    }
}

