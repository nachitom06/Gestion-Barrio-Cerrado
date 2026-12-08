package Clases;

import Enumeradores.EspacioComun;

import java.time.LocalDate;

public class Reservas {
    private LocalDate fecha;
    private EspacioComun espacioComun;
    private int numLote;

    public Reservas(LocalDate fecha, EspacioComun espacioComun, int numLote) {
        this.fecha = fecha;
        this.espacioComun = espacioComun;
        this.numLote = numLote;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public EspacioComun getEspacioComun() {
        return espacioComun;
    }

    public int getNumLote() {
        return numLote;
    }

    @Override
    public String toString() {
        return "Reservas{" +
                "Fecha: " + fecha +"\n" +
                "Espacio comun: " + espacioComun +"\n" +
                "Numero lote:" + numLote +"\n" +
                '}';
    }
}
