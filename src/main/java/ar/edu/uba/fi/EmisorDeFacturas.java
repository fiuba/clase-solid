package ar.edu.uba.fi;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class EmisorDeFacturas {
    public void emitirFacturaA(Cliente unCliente) {
        try {
            String nombreArchivo = "facturaA.txt";
            Alquiler ultimoAlquiler = unCliente.obtenerUltimoAlquiler();
            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo));
            writer.write("************************************\n");
            writer.write("      FACTURA A DE ALQUILER         \n");
            writer.write("************************************\n");
            writer.write("Cliente: " + unCliente.getNombre() + "\n");
            writer.write("************************************\n");
            writer.write("DATOS DEL EMISOR: ALGO3 SRL\n");
            writer.write("CUIL: 20-402130213-7\n");
            writer.write("************************************\n");
            writer.write("Vehículo alquilado: " + ultimoAlquiler.nombreDelVehiculo() + "\n");
            writer.write("Días alquilados: " + ultimoAlquiler.dias() + "\n");
            writer.write("************************************\n");
            writer.write("TOTAL: $" + ultimoAlquiler.calcularPrecio() + "\n");
            writer.write("************************************\n");
            writer.close();
            System.out.println("Factura generada correctamente en el archivo: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public void emitirFacturaB(Cliente unCliente) {
        try {
            String nombreArchivo = "facturaB.txt";
            Alquiler ultimoAlquiler = unCliente.obtenerUltimoAlquiler();
            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo));
            writer.write("************************************\n");
            writer.write("      FACTURA B DE ALQUILER         \n");
            writer.write("************************************\n");
            writer.write("Cliente: " + unCliente.getNombre() + "\n");
            writer.write("************************************\n");
            writer.write("Vehículo alquilado: " + ultimoAlquiler.nombreDelVehiculo() + "\n");
            writer.write("Días alquilados: " + ultimoAlquiler.dias() + "\n");
            writer.write("************************************\n");
            writer.write("TOTAL: $" + ultimoAlquiler.calcularPrecio() + "\n");
            writer.write("************************************\n");
            writer.close();
            System.out.println("Factura generada correctamente en el archivo: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public void emitirFacturaC(Cliente unCliente) {
        try {
            String nombreArchivo = "facturaC.txt";
            Alquiler ultimoAlquiler = unCliente.obtenerUltimoAlquiler();
            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo));
            writer.write("************************************\n");
            writer.write("      FACTURA C DE ALQUILER         \n");
            writer.write("************************************\n");
            writer.write("Vehículo alquilado: " + ultimoAlquiler.nombreDelVehiculo() + "\n");
            writer.write("Días alquilados: " + ultimoAlquiler.dias() + "\n");
            writer.write("************************************\n");
            writer.write("TOTAL: $" + ultimoAlquiler.calcularPrecio() + "\n");
            writer.write("************************************\n");
            writer.close();
            System.out.println("Factura generada correctamente en el archivo: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
}
