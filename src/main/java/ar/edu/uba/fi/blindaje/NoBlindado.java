package ar.edu.uba.fi.blindaje;

public class NoBlindado implements Blindaje {
    @Override
    public Double modificarPrecio(double precio) {
        return precio;
    }
}
