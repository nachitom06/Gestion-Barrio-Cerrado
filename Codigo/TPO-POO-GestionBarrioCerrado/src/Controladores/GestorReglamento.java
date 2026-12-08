package Controladores;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLOutput;

public class GestorReglamento {
    public static String leerReglamento(){
        String regla="";
        try(BufferedReader bf=new BufferedReader(new FileReader("C:\\Users\\ignac\\IdeaProjects\\TPO-POO-GestionBarrioCerrado\\src\\Persistencia\\Reglamento.txt"))){
            String linea;
            while((linea= bf.readLine())!=null){
                regla=regla+linea+"\n";
            }
        } catch (IOException e){
            System.out.println("error, no existe el archivo");
        }
        return regla;
    }
}
