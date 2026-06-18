package org.example;

public class Pelicula extends Contenido {
    private String director;

    public Pelicula(String titulo, String genero, int duracion, String director) {
        super(titulo, genero, duracion);
        this.director = director;
    }

    public void reproducir() { System.out.println("Reproduciendo película: " + getTitulo()); }
    public String obtenerTipoContenido() { return "Película"; }
    public int obtenerTiempoTotal() { return getDuracion(); }
    public void obtenerDatosParticulares() { System.out.println("Director: " + director); }
}