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
public class Cola {

    private Nodo prim, ult;
    private int cantClientes;
    LocalDateTime hora = LocalDateTime.now();

    public boolean esVacia() {
        return prim == null;
    }

    //Encolar
    public void asignar(String nombre, String id, int edad, String tramite, TipoCliente tipo, LocalDateTime horaCreacion, LocalDateTime horaAtencion) {

        Nodo nuevo = new Nodo(new Dato(nombre, id, edad, tramite, tipo, horaCreacion, horaAtencion));
        if (esVacia()) {
            prim = ult = nuevo;

        } else {
            ult.setSig(nuevo);
            ult = nuevo;
        }

    }

    //Atender
    public void TiqueteAtendido() {
        if (esVacia()) {
            JOptionPane.showMessageDialog(null, "Error, nombres no encontrados");
        } else {
            Nodo aux = prim;
            prim = prim.getSig();
            if (prim == null) {
                ult = null;

            }
            
            JOptionPane.showMessageDialog(null, "Es su turno de ser atendido, pase a la caja, " + aux); //Mensaje para indicarle al cliente que es su turno
        }

    }

    @Override
    public String toString() {
        String r = "COLA:\n";
        Nodo aux = prim;
        while (aux != null) {
            r += aux + "\n";
            aux = aux.getSig();
        }
        return r;
    }
}
