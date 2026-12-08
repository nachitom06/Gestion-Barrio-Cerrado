package Clases;

import Interfaces.PersistenciaLogExpensas;

import java.io.*;
import java.time.LocalDate;

public class PersistenciaTXTLogs implements PersistenciaLogExpensas {
    @Override
    public void guardarFechaCalculo(LocalDate fecha) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\ignac\\IdeaProjects\\TPO-POO-GestionBarrioCerrado\\src\\Persistencia\\LogExpensas.txt", true))) {
            bw.write(fecha.toString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    @Override
    public LocalDate obtenerUltimaFechaCalculo(){
        String ultima=null;
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\ignac\\IdeaProjects\\TPO-POO-GestionBarrioCerrado\\src\\Persistencia\\LogExpensas.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.isBlank()) {
                    ultima = linea;
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        if(ultima==null){
            return null;
        }
        return LocalDate.parse(ultima);
    }

}
