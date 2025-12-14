/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;



import java.awt.HeadlessException;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

public class Reportes {

    File archivo = new File("prod.txt");

    public void reporteCajas() {

        try {
            FileReader reader = new FileReader(archivo);
            String textoArchivo = "";
            int i;

            while ((i = reader.read()) != -1) {
                textoArchivo += (char) i;
            }
            reader.close();

            String[] lineas = textoArchivo.split("\n");
            String[] config = lineas[0].split(",");
            int atendidosA = Integer.parseInt(config[4]);
            int atendidosB = Integer.parseInt(config[5]);
            int atendidosP = Integer.parseInt(config[6]);
            int total = atendidosA + atendidosB + atendidosP;
            String cajaMayor = "Caja A";
            int mayor = atendidosA;

            if (atendidosB > mayor) {
                mayor = atendidosB;
                cajaMayor = "Caja B";
            }

            if (atendidosP > mayor) {
                mayor = atendidosP;
                cajaMayor = "Caja Preferencial";
            }

            JOptionPane.showMessageDialog(null,"REPORTE\n"
            + "Caja que atendió más clientes: " + cajaMayor + "\n"
            + "Cantidad atendida: " + mayor + "\n"
            + "Total de clientes atendidos: " + total
            );

        } catch (HeadlessException | IOException | NumberFormatException e) {
            }
    }
}

