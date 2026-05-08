package ar.edu.uba.fi.vehiculos;

import ar.edu.uba.fi.Tiempo;

public class Camion extends Vehiculo {

    public Camion(String patente) {
        super(patente);
    }

    @Override
    public Double alquilar(Tiempo tiempo) {
        return 30000.00;
    }
}
