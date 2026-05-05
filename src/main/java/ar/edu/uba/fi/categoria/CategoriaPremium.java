package ar.edu.uba.fi.categoria;

public class CategoriaPremium implements Categoria {
    @Override
    public int precioPlazas(int plazas) {
        return plazas * 150;
    }
}
