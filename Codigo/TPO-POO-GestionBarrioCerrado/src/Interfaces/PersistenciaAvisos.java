package Interfaces;

import Clases.Autorizaciones;
import Clases.Aviso;
import Controladores.GestorAutorizaciones;
import Controladores.GestorExpensas;

import java.util.List;

public interface PersistenciaAvisos {
    boolean guardarAviso(Aviso aviso);
    List<Aviso> cargarAvisos();

}
