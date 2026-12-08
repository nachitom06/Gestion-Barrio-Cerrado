package Interfaces;

import Clases.Reservas;

import java.util.List;

public interface PersistenciaReservas {
    boolean guardarReserva(Reservas reservas);
    void limpiarReservas();
    List<Reservas> cargarReservas();
}
