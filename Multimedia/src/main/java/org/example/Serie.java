package org.example;

public class Serie extends Contenido {
    private int temporadas;
    private int episodiosPorTemporada;

    public Serie(String titulo, String genero, int duracion, int temporadas, int episodiosPorTemporada) {
        super(titulo, genero, temporadas * episodiosPorTemporada * duracion); // Calculo total
        this.temporadas = temporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    public void reproducir() { System.out.println("Reproduciendo serie: " + getTitulo()); }
    public String obtenerTipoContenido() { return "Serie"; }
    public int obtenerTiempoTotal() { return getDuracion(); }
    public int getNumeroEpisodios() { return temporadas * episodiosPorTemporada; }
    public void obtenerDatosParticulares() { System.out.println("Temporadas: " + temporadas + " | Episodios: " + getNumeroEpisodios()); }
}