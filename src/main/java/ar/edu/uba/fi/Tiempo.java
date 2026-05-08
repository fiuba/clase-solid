package ar.edu.uba.fi;

public class Tiempo {
    private int dias;
    private int horas;

    public Tiempo(int dias, int horas){
        this.dias = dias;
        this.horas = horas;
    }

    public int calcularHoras() {
        return horas + (dias * 24);
    }

    public int calcularDias() {
        int cantidadDeDias = dias;
        if(horas > 0){
            cantidadDeDias++;
        }
        return cantidadDeDias;
    }
}
