/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import javax.swing.JOptionPane;

/**
 *
 * @author mumir
 */
public class Login {
    private String nombreUsuario;
    private String contrasenia;

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombre) {
        this.nombreUsuario = nombre;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public Login() {
        this.nombreUsuario = nombreUsuario;
        this.contrasenia = contrasenia;
    }
    
    
    public void MenuLogin(){
        String username =  JOptionPane.showInputDialog("Ingrese su nombre de usuario:");
        String usercont = JOptionPane.showInputDialog("Ingrese su contraseña:");
        
        if(username.equals(nombreUsuario) && usercont.equals(contrasenia)){
            JOptionPane.showMessageDialog(null, "Bienvenido.");
        } else {
            JOptionPane.showMessageDialog(null, "Error: Usuario o contraseña incorrectos.");
        }
            
    }   
}
