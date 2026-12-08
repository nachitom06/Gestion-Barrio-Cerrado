package Clases;

import Interfaces.PersistenciaAvisos;
import Interfaces.PersistenciaLotes;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaTXTAvisos implements PersistenciaAvisos {
    @Override
    public boolean guardarAviso(Aviso aviso) {
        String reclamoGuardar = "autor:" + aviso.getAutor() + "|fecha:" +aviso.getFecha()+ "|titulo:" +aviso.getTitulo()+ "|textoDescripcion:" +aviso.getTextoDescripcion();
        try (FileWriter fw = new FileWriter("C:/Users/ignac/IdeaProjects/TPO-POO-GestionBarrioCerrado/src/Persistencia/Avisos.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(reclamoGuardar);
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    @Override
    public List<Aviso> cargarAvisos() {
        List<Aviso> listaAviso = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("C:/Users/ignac/IdeaProjects/TPO-POO-GestionBarrioCerrado/src/Persistencia/Avisos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes=linea.split("\\|");
                LocalDate fecha=LocalDate.now();
                String autor="";
                String titulo="";
                String textoDescripcion="";
                for (String parte : partes) {
                    String[] claveValor = parte.split(":",2);
                    if (claveValor.length == 2) {
                        switch (claveValor[0]) {
                            case "fecha":
                                fecha=LocalDate.parse(claveValor[1]);
                                break;
                            case "autor":
                                autor=claveValor[1];
                                break;
                            case "titulo":
                                titulo=claveValor[1];
                                break;
                            case "textoDescripcion":
                                textoDescripcion=claveValor[1];
                                break;
                        }
                    }
                }
                Aviso aviso = new Aviso(fecha,titulo,textoDescripcion,autor);
                listaAviso.add(aviso);
            }
        } catch (IOException e) {
            System.out.println("Error al leer avisos: " + e.getMessage());
        }
        return listaAviso;
    }
}


