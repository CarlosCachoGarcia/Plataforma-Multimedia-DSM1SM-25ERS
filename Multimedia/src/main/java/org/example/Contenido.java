package org.example;

public abstract class Contenido {
    private String titulo;
    private String genero;
    private int duracion;

    public Contenido(String titulo, String genero, int duracion) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
    }

    // Métodos Abstractos (Contrato obligatorio)
    public abstract void reproducir();
    public abstract String obtenerTipoContenido();
    public abstract int obtenerTiempoTotal();
    public abstract void obtenerDatosParticulares();

    // Método Concreto (Compartido)
    public void obtenerDatosGenerales() {
        System.out.println("Título: " + titulo + " | Género: " + genero + " | Duración: " + duracion + " min");
    }

    public int getDuracion() { return duracion; }
    public String getTitulo() { return titulo; }
}