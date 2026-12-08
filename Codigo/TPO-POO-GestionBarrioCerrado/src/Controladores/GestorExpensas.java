package Controladores;

import Clases.Expensas;
import Clases.Lote;
import Clases.PersistenciaTXTExpensas;
import Enumeradores.Mes;
import Interfaces.PersistenciaLogExpensas;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GestorExpensas {
    private List<Lote> lotes=new ArrayList<>();
    private List<Expensas> expensasSistema=new ArrayList<>();

    public void registrarPago(Lote lote,double monto){
        lote.getExpensasPendientes().poll();
        System.out.println("se registro el pago");
    }

    public List<Expensas> getExpensasSistema() {
        return expensasSistema;
    }

    public void setExpensasSistema(List<Expensas> expensasSistema) {this.expensasSistema = expensasSistema;}

    public double calcularExpensas(double importeTotal){
        return importeTotal/150; //son 150 lotes
    }

    public boolean mesCalculado(PersistenciaLogExpensas persistenciaLogExpensas){
        LocalDate ultimaLinea=persistenciaLogExpensas.obtenerUltimaFechaCalculo();
        LocalDate hoy=LocalDate.now();
        return (ultimaLinea!=null && ultimaLinea.getMonth()==hoy.getMonth() && ultimaLinea.getYear()==hoy.getYear());
    }

    public void generarExpensa(double importeTotal, PersistenciaLogExpensas persistenciaLogExpensas, PersistenciaTXTExpensas persistenciaTXTExpensas){
        if(mesCalculado(persistenciaLogExpensas)){
            throw new IllegalArgumentException("ya se calcularon las expensas del mes");
        }
        double importe=calcularExpensas(importeTotal);
        Mes mes = Mes.valueOf(LocalDate.now().getMonth().getDisplayName(TextStyle.FULL, Locale.of("es", "ES")).toUpperCase()); //el valor me lo daba en ingles y se me complico como poder guardarlo correctamente, encontre esta funcion que cambia a español para facilitarme el trabajo
        for (Lote lote : lotes) {
            Expensas nueva = new Expensas(mes, importe, lote);
            lote.agregarExpensasPendientes(nueva);
            expensasSistema.add(nueva);
        }
        persistenciaTXTExpensas.guardarTodasLasExpensas(expensasSistema);
        persistenciaLogExpensas.guardarFechaCalculo(LocalDate.now());
    }

    public Expensas obtenerDeudaMasAntigua(Lote lote){
        return lote.getExpensasPendientes().peek();
    }
    public double calcularMontoTotalAPagar(Expensas expensas){
        if(expensas==null){
            return 0.00;
        }
        return expensas.getImporte()*expensas.calcularInteres();
    }
    public boolean verificarMorosidad(Lote lote){
        if (lote.getExpensasPendientes().size()>=3){
            lote.setMoroso(true);
            return true;
        } else {
            return false;
        }
    }
    public Lote buscarLoteEnElSistema(int numLote){
        for (Lote lote: lotes) {
            if (lote.getNumLote()==numLote) {
                return lote;
            }
        }
        return null;
    }

    public void agregarLotes(Lote lote) {
        this.lotes.add(lote);
    }
}
