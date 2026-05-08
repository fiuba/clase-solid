package ar.edu.uba.fi.blindaje;

public class Blindado implements Blindaje {
    @Override
    public Double modificarPrecio(double precio) {
        return precio * 1.15;
    }
}
