/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import java.awt.HeadlessException;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 *
 * @author mumir
 */
public class ColaA {
    private Nodo prim, ult;
    private int cantClientes = 0;
    LocalDateTime hora = LocalDateTime.now();
    
    File archivo = new File("prod.txt");
    String Nombre;
    private String id;
    private int eadad;
    private String tramite;
    private String tipo;
    private int atendidosA;
    

    public boolean esVacia() {
        return prim == null;
    }

    //Encolar
    public void asignarA(String nombre, String id, int edad, String tramite, TipoCliente tipo , LocalDateTime horaCreacion, LocalDateTime horaAtencion) {
        Nodo nuevo=new Nodo(new Dato(nombre, id, edad, tramite, tipo, horaCreacion, horaAtencion));
        
        try {
            if (esVacia()) {
            prim = ult = nuevo;
            JOptionPane.showMessageDialog(null, nuevo + " regristrado en caja 1");
            
            
        } else {
            if (nuevo.getSig() == null) {
                ult.setSig(nuevo);
                ult = nuevo;
                JOptionPane.showMessageDialog(null, nuevo + " será atendido en la caja 1. \nHay " + cantClientes + " clientes adelante suyo.");
            }
        }
            FileWriter writer = new FileWriter(archivo, true);
            writer.write(nombre + "," + id + "," + edad + "," + tramite + "," + tipo + ",0\n");
            writer.close();
            cantClientes += 1;    

            } catch (HeadlessException | IOException | NumberFormatException e) {
            }
        
    }

    //Atender
    public void TiqueteAtendidoA() {
    try {
        FileReader reader = new FileReader(archivo);
        String textoArchivo = "";
        int i;

        while ((i = reader.read()) != -1) {
            textoArchivo += (char) i;
        }
        reader.close();

        String[] lineas = textoArchivo.split("\n");

        boolean atendido = false;

        for (int j = 1; j < lineas.length; j++) {
            String[] datos = lineas[j].split(",");

            if (datos.length == 6 && datos[5].equals("0")) {
                String nombre = datos[0];
                JOptionPane.showMessageDialog(null,nombre + " es su turno de ser atendido, pase a la caja.");

                datos[5] = "1";
                lineas[j] = String.join(",", datos);

                String[] config = lineas[0].split(",");
                config[4] = String.valueOf(atendidosA);
                lineas[0] = String.join(",", config);
                atendido = true;
                atendidosA++;
                break;
            }
        }

        if (atendido == false) {
            JOptionPane.showMessageDialog(null, "No hay clientes pendientes");
            return;
        }

        FileWriter writer = new FileWriter(archivo);
        for (String linea : lineas) {
            writer.write(linea + "\n");
        }
        writer.close();

    } catch (HeadlessException | IOException | NumberFormatException e) {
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
