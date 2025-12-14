/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import javax.swing.JOptionPane;
import java.time.LocalDateTime;

/**
 *
 * @author mumir
 */
public class Login {
    Reportes reporte =new Reportes();
    ColaA colaA = new ColaA();
    ColaB colaB = new ColaB();
    ColaP colaP = new ColaP();
    

    private String nombreUsuario="admin";
    private String contraseña="1234";

    public String getNombre() {
        return nombreUsuario;
    }

    public void setNombre(String nombre) {
        this.nombreUsuario = nombre;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public void Login() {
    boolean acceso = false;

    while (acceso==false) {

        String username = JOptionPane.showInputDialog("Ingrese su nombre de usuario:");
        String usercont = JOptionPane.showInputDialog("Ingrese su contraseña:");

        if (username.equals(nombreUsuario) && usercont.equals(contraseña)) {
            JOptionPane.showMessageDialog(null, "Bienvenido.");
            acceso = true;
        } else {
            JOptionPane.showMessageDialog(null, "Error: Usuario o contraseña incorrectos.");
        }
    }
}
    public void MenuLogin() {
        String opcion = "0";
        
        while(!opcion.equals("5")) {
            opcion = JOptionPane.showInputDialog("Ingrese la acción que desea realizar en el sistema:\n"
                    + "1: Ingresar un usuario\n"
                    + "2: Atender un tiquete\n"
                    + "3: Ver reportes\n"
                    + "4: ver tipo de cambio\n"
                    + "5: salir\n");
           
            switch(opcion){
                case "1": 
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
                    String id = JOptionPane.showInputDialog("Ingrese el ID del cliente:");
                    int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad del cliente:"));
                    String tramite = JOptionPane.showInputDialog("Ingrese el trámite:\n-Depositos\n-Retiros\n-Cambio de divisas");
                    String tipoC = JOptionPane.showInputDialog("Ingrese el tipo de cliente: \n-P: Preferencial \n-A: Solo un tramite\n-B: Dos o más tramites  ");
                    TipoCliente tipo = null;
                    LocalDateTime hora = LocalDateTime.now();

                    if (tipoC.equalsIgnoreCase("P")) {
                        tipo = TipoCliente.P;
                    } else if (tipoC.equalsIgnoreCase("A")) {
                        tipo = TipoCliente.A;
                    } else if (tipoC.equalsIgnoreCase("B")) {
                        tipo = TipoCliente.B;
                    }
                    if (tipo == TipoCliente.P) {
                        colaP.asignarP(nombre, id, edad, tramite, tipo, hora);
                    } else if (tipo == TipoCliente.A) {
                        colaA.asignarA(nombre, id, edad, tramite, tipo, hora);
                    } else if (tipo == TipoCliente.B) {
                        colaB.asignarB(nombre, id, edad, tramite, tipo, hora);
                    }
                    break;
                case "2": 
                    String tipoCola = JOptionPane.showInputDialog("¿De qué cola desea atender un cliente?");
                    if (tipoCola.equalsIgnoreCase("P")) {
                        colaP.TiqueteAtendidoP();
                    } else if (tipoCola.equalsIgnoreCase("A")) {
                        colaA.TiqueteAtendidoA();
                    } else if (tipoCola.equalsIgnoreCase("B")) {
                        colaB.TiqueteAtendidoB();
                    }
                    break;
                case "3":
                    reporte.reporteCajas();
                    break;
                case "4":
                    Configuracion.tipoCambio();
                    break;
                case "5": 
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida, intente de nuevo");
                    break;
                                
            }
            
                    
        }
        
    }
}
