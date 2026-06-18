package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    static ArrayList<Contenido> datos = new ArrayList<Contenido>();
    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int op = 0;
        while (op != 8) {
            System.out.println("\n=== PLATAFORMA MULTIMEDIA ===");
            System.out.println("1. Registrar película");
            System.out.println("2. Registrar serie");
            System.out.println("3. Registrar podcast");
            System.out.println("4. Mostrar todo (Datos Generales y Particulares)");
            System.out.println("5. Filtrar por tipo (Película, Serie o Podcast)");
            System.out.println("6. Mostrar tiempo total de cada contenido");
            System.out.println("7. Reproducir todo");
            System.out.println("8. Salir");
            System.out.print("Elige una opción: ");

            try {
                op = Integer.parseInt(leer.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
                continue;
            }

            // Variables comunes para la captura
            String titulo, genero;
            int duracion;

            switch (op) {
                case 1:
                    System.out.println("\n--- REGISTRAR PELÍCULA ---");
                    System.out.print("Título: "); titulo = leer.readLine();
                    System.out.print("Género: "); genero = leer.readLine();
                    System.out.print("Duración (minutos): "); duracion = Integer.parseInt(leer.readLine());
                    System.out.print("Director: "); String director = leer.readLine();

                    datos.add(new Pelicula(titulo, genero, duracion, director));
                    System.out.println("¡Película registrada con éxito!");
                    break;

                case 2:
                    System.out.println("\n--- REGISTRAR SERIE ---");
                    System.out.print("Título: "); titulo = leer.readLine();
                    System.out.print("Género: "); genero = leer.readLine();
                    System.out.print("Duración promedio por cap (minutos): "); duracion = Integer.parseInt(leer.readLine());
                    System.out.print("Número de temporadas: "); int temporadas = Integer.parseInt(leer.readLine());
                    System.out.print("Episodios por temporada: "); int episodios = Integer.parseInt(leer.readLine()); // Nuevo dato necesario para el cálculo

                    datos.add(new Serie(titulo, genero, duracion, temporadas, episodios));
                    System.out.println("¡Serie registrada con éxito!");
                    break;

                case 3:
                    System.out.println("\n--- REGISTRAR PODCAST ---");
                    System.out.print("Título: "); titulo = leer.readLine();
                    System.out.print("Género: "); genero = leer.readLine();
                    System.out.print("Duración (minutos): "); duracion = Integer.parseInt(leer.readLine());
                    System.out.print("Nombre del presentador: "); String presentador = leer.readLine();

                    datos.add(new Podcast(titulo, genero, duracion, presentador));
                    System.out.println("¡Podcast registrado con éxito!");
                    break;

                case 4:
                    System.out.println("\n--- TODO EL CONTENIDO REGISTRADO ---");
                    if (datos.isEmpty()) System.out.println("No hay contenido.");
                    for (Contenido c : datos) {
                        c.obtenerDatosGenerales();
                        c.obtenerDatosParticulares();
                        System.out.println("---------------------------------");
                    }
                    break;

                case 5:
                    System.out.println("\n¿Qué tipo de contenido deseas ver?");
                    System.out.println("1. Películas | 2. Series | 3. Podcasts");
                    System.out.print("Elige: ");
                    String filtro = leer.readLine();

                    System.out.println("\n--- RESULTADOS DEL FILTRO ---");
                    for (Contenido c : datos) {
                        // Usamos obtenerTipoContenido() como pidió la tarea
                        if (filtro.equals("1") && c.obtenerTipoContenido().equals("Película")) {
                            c.obtenerDatosGenerales();
                            c.obtenerDatosParticulares();
                        } else if (filtro.equals("2") && c.obtenerTipoContenido().equals("Serie")) {
                            c.obtenerDatosGenerales();
                            c.obtenerDatosParticulares();
                            // Aquí cumplimos el requisito de mostrar episodios solo en series
                            System.out.println("-> Número total de episodios: " + ((Serie) c).getNumeroEpisodios());
                        } else if (filtro.equals("3") && c.obtenerTipoContenido().equals("Podcast")) {
                            c.obtenerDatosGenerales();
                            c.obtenerDatosParticulares();
                        }
                    }
                    break;

                case 6:
                    System.out.println("\n--- TIEMPO TOTAL DE REPRODUCCIÓN ---");
                    if (datos.isEmpty()) System.out.println("No hay contenido.");
                    for (Contenido c : datos) {
                        System.out.println(c.getTitulo() + " (" + c.obtenerTipoContenido() + "): " + c.obtenerTiempoTotal() + " minutos en total.");
                    }
                    break;

                case 7:
                    System.out.println("\n REPRODUCIENDO PLAYLIST ");
                    if (datos.isEmpty()) System.out.println("No hay contenido.");
                    for (Contenido c : datos) {
                        c.reproducir();
                    }
                    System.out.println("---------------------------------");
                    break;

                case 8:
                    System.out.println("Saliendo del sistema de streaming... ¡Adiós!");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
                    break;
            }
        }
    }
}