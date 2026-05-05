package ar.edu.uba.fi.categoria;

public class CategoriaNormal implements Categoria {
    @Override
    public int precioPlazas(int plazas) {
        return plazas * 100;
    }
}
