package Clases;

import java.time.LocalDate;

public class Aviso {
    private LocalDate fecha;
    private String titulo;
    private String textoDescripcion;
    private String autor;

    public Aviso(String titulo, String textoDescripcion) {
        this.titulo = titulo;
        this.textoDescripcion = textoDescripcion;
        this.autor="Administrador general";
        this.fecha=LocalDate.now();
    }

    public Aviso(LocalDate fecha, String titulo, String textoDescripcion, String autor) {
        this.fecha = fecha;
        this.titulo = titulo;
        this.textoDescripcion = textoDescripcion;
        this.autor = autor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTextoDescripcion() {
        return textoDescripcion;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "Aviso{" +
                "Autor:'" + autor + '\n' +
                "Fecha=" + fecha + '\n' +
                "Titulo='" + titulo + '\n' +
                "Texto descripcion='" + textoDescripcion + '\n' +
                '}';
    }
}
