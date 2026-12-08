package Clases;

import Enumeradores.EstadoExpensas;
import Enumeradores.Mes;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Expensas {
    private Mes mes;
    private double importe;
    private LocalDate fechaVencimiento;
    private EstadoExpensas estadoExpensas;
    private Lote lote;
    private double importePendiente;

    public Expensas(Mes mes, double importe, Lote lote) {
        this.mes = mes;
        this.importe = importe;
        this.fechaVencimiento = LocalDate.now().plusMonths(1).withDayOfMonth(11);
        this.estadoExpensas = EstadoExpensas.PENDIENTE;
        this.lote = lote;
        this.importePendiente=importe;

    }

    public Expensas(Mes mes, double importe, LocalDate fechaVencimiento, Lote lote) {
        this.mes = mes;
        this.importe = importe;
        this.fechaVencimiento = fechaVencimiento;
        this.lote = lote;
        this.importePendiente = importe;
    }

    public Mes getMes() {
        return mes;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public Lote getLote() {
        return lote;
    }

    public EstadoExpensas getEstadoExpensas() {
        return estadoExpensas;
    }

    public double getImportePendiente() {
        return importePendiente;
    }

    public double getImporte() {
        return importe;
    }

    public void setImportePendiente(double importePendiente) {
        this.importePendiente = importePendiente;
    }


    public void setEstadoExpensas(EstadoExpensas estadoExpensas) {
        this.estadoExpensas = estadoExpensas;
    }
    public double calcularInteres(){
        LocalDate ahora=LocalDate.now();
        double multiplicadorInteres=1.0;
        double interes=0.0;
        long mesesQuePasaron=ChronoUnit.MONTHS.between(this.fechaVencimiento,ahora);
        if (ahora.isAfter(this.fechaVencimiento) && mesesQuePasaron == 0){
            interes=0.03;
        } else if (ahora.isAfter(this.fechaVencimiento)){
            interes=0.03*(mesesQuePasaron+1);
        }
        multiplicadorInteres+=interes;
        return multiplicadorInteres;
    }
}
