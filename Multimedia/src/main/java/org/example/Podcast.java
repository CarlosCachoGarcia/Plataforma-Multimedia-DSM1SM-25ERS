package org.example;

public class Podcast extends Contenido {
    private String presentador;

    public Podcast(String titulo, String genero, int duracion, String presentador) {
        super(titulo, genero, duracion);
        this.presentador = presentador;
    }

    public void reproducir() { System.out.println("Reproduciendo podcast de: " + presentador); }
    public String obtenerTipoContenido() { return "Podcast"; }
    public int obtenerTiempoTotal() { return getDuracion(); }
    public void obtenerDatosParticulares() { System.out.println("Presentador: " + presentador); }
}