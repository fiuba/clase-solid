package ar.edu.uba.fi.vehiculos;

import ar.edu.uba.fi.blindaje.Blindaje;
import ar.edu.uba.fi.categoria.Categoria;

public class Coche extends Vehiculo {

    private final int plazas;
    private final Categoria categoria;
    private final Blindaje blindaje;

    public Coche(String patente, int plazas, Categoria categoria, Blindaje blindaje) {
        super(patente);
        this.plazas = plazas;
        this.categoria = categoria;
        this.blindaje = blindaje;
    }

    public Double alquilarPorDias(int dias) {
        double precio = (500 + categoria.precioPlazas(plazas)) * dias;
        return blindaje.modificarPrecio(precio);
    }
}
