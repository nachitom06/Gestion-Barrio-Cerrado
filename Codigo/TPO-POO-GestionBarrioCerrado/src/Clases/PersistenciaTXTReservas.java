package Clases;

import Enumeradores.EspacioComun;
import Interfaces.PersistenciaLogExpensas;
import Interfaces.PersistenciaReservas;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaTXTReservas implements PersistenciaReservas {
    @Override
    public boolean guardarReserva(Reservas reservas){
        String lineaGuardar="fecha:"+reservas.getFecha()+"|espacioComun:"+reservas.getEspacioComun()+"|numLote:"+reservas.getNumLote();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\ignac\\IdeaProjects\\TPO-POO-GestionBarrioCerrado\\src\\Persistencia\\Reservas.txt", true))) {
            bw.write(lineaGuardar);
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    @Override
    public void limpiarReservas() {
        try (FileWriter fw = new FileWriter("C:\\Users\\ignac\\IdeaProjects\\TPO-POO-GestionBarrioCerrado\\src\\Persistencia\\Reservas.txt")) {   // false = pisa el archivo y lo deja vacío
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    @Override
    public List<Reservas> cargarReservas(){
        List<Reservas> llistaReservas=new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\ignac\\IdeaProjects\\TPO-POO-GestionBarrioCerrado\\src\\Persistencia\\Reservas.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes=linea.split("\\|");
                LocalDate fecha=null;
                EspacioComun espacioComun=null;
                int numLote=0;
                for (String parte: partes) {
                    String[] claveValor=parte.split(":");
                    if (claveValor.length==2){
                        switch (claveValor[0]){
                            case "fecha":
                                fecha=LocalDate.parse(claveValor[1]);
                                break;
                            case "espacioComun":
                                espacioComun=EspacioComun.valueOf(claveValor[1]);
                                break;
                            case "numLote":
                                numLote=Integer.parseInt(claveValor[1]);
                                break;
                        }
                    }
                }
                Reservas reservas1=new Reservas(fecha,espacioComun,numLote);
                llistaReservas.add(reservas1);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return llistaReservas;
    }

}
