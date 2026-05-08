package ar.edu.uba.fi.vehiculos;

import ar.edu.uba.fi.Tiempo;

public class Microbus extends Vehiculo {

    public Microbus(String patente) {
        super(patente);
    }

    @Override
    public Double alquilar(Tiempo tiempo) {
        return Double.valueOf((1500 * tiempo.calcularDias()) + 500);
    }
}
