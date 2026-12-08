package Controladores;

import Clases.Aviso;
import Interfaces.PersistenciaAvisos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorAvisos {
    private List<Aviso> avisos = new ArrayList<>();
    private PersistenciaAvisos persistencia;

    public GestorAvisos(PersistenciaAvisos persistencia) {
        this.avisos = persistencia.cargarAvisos();
        this.persistencia = persistencia;
    }

    public void publicarAviso(String titulo,String descripcion){
        if(titulo==null || titulo.isEmpty()){
            throw new IllegalArgumentException("titulo vacio");
        }
        if(descripcion==null || descripcion.isEmpty()){
            throw new IllegalArgumentException("descripcion vacia");
        }
        Aviso aviso=new Aviso(titulo,descripcion);
        boolean guardado=persistencia.guardarAviso(aviso);
        if (!guardado){
            throw new IllegalArgumentException("no se guardo el aviso");
        }
        avisos.add(aviso);
    }

    public List<Aviso> listarAvisos() {
        List<Aviso> copiaParaDarVuelta=new ArrayList<>(avisos);
        Collections.reverse(copiaParaDarVuelta);
        return copiaParaDarVuelta;
    }
}
