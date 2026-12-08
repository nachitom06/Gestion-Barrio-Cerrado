package Interfaces;

import java.time.LocalDate;

public interface PersistenciaLogExpensas {
    void guardarFechaCalculo(LocalDate fecha);
    LocalDate obtenerUltimaFechaCalculo();
}