package ar.edu.uba.fi.vehiculos;

import ar.edu.uba.fi.Tiempo;
import ar.edu.uba.fi.excepciones.BicicletaNoSeAlquilaPorDiasException;

public class Bicicleta extends Vehiculo {

    public Bicicleta(String patente) {
        super(patente);
    }

    @Override
    public Double alquilar(Tiempo tiempo) {
        return (double) (tiempo.calcularHoras() * 1200);
    }
}
