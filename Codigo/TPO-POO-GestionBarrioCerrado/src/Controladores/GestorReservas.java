package Controladores;

import Clases.Lote;
import Clases.PersistenciaTXTReservas;
import Clases.Reservas;
import Enumeradores.EspacioComun;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorReservas {
    private List<Reservas> reservas;
    private PersistenciaTXTReservas persistenciaTXTReservas;
    private GestorExpensas gestorExpensas;

    public GestorReservas(PersistenciaTXTReservas persistenciaTXTReservas, GestorExpensas gestorExpensas) {
        this.persistenciaTXTReservas = persistenciaTXTReservas;
        this.gestorExpensas = gestorExpensas;
        this.reservas=new ArrayList<>(persistenciaTXTReservas.cargarReservas());
        descartarVencidas();
    }
    private void descartarVencidas() {
        LocalDate hoy=LocalDate.now();
        for (Reservas reservas1: reservas) {
            if (!reservas1.getFecha().equals(hoy)) {
                reservas.clear();
                persistenciaTXTReservas.limpiarReservas();
                return;
            }
        }
    }
    public boolean disponible(EspacioComun espacioComun){
        descartarVencidas();
        for(Reservas reservas2:reservas){
            if(reservas2.getEspacioComun()==espacioComun){
                return false;
            }
        }
        return true;
    }

    public void reservar(EspacioComun espacioComun, int numLote){
        Reservas nuevaReserva = new Reservas(LocalDate.now(),espacioComun,numLote);
        boolean reservo=persistenciaTXTReservas.guardarReserva(nuevaReserva);
        if (!reservo) {
            throw new IllegalStateException("No se pudo guardar la reserva");
        }
        if (!disponible(espacioComun)) {
            throw new IllegalArgumentException("ese espacio ya esta reservado hoy");
        }
        reservas.add(nuevaReserva);
    }

    public List<Reservas> resrvasDia() {
        descartarVencidas();
        List<Reservas> todo=new ArrayList<>(reservas);
        return todo;
    }
}
