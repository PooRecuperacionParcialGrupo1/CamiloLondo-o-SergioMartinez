/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pppoog1;

import java.util.ArrayList;

public class AppStreaming {
    public static void main(String[] args) {
        
        // PUNTO 4 
        
        ArrayList<Pelicula> listaPeliculas = new ArrayList<>();
        
        
        ArrayList<Podcast> listaPodcasts = new ArrayList<>();
        
        
        agregarPeliculaSiNoExiste(listaPeliculas, new Pelicula("Christopher Nolan", "Interestelar", 148, 2010));
        agregarPeliculaSiNoExiste(listaPeliculas, new Pelicula("Steve Jobs", "Jurassic Park", 127, 2025));
        agregarPeliculaSiNoExiste(listaPeliculas, new Pelicula("James Cameron", "Avatar", 162, 2021));
        agregarPeliculaSiNoExiste(listaPeliculas, new Pelicula("Christopher Nolan", "The Dark Knight", 152, 2019));
        
        agregarPodcastSiNoExiste(listaPodcasts, new Podcast("Sebastian Lopez", "The Experience", 180, 2023));
        agregarPodcastSiNoExiste(listaPodcasts, new Podcast("jhon wick", " Fridman Podcast", 120, 2024));
        agregarPodcastSiNoExiste(listaPodcasts, new Podcast("Jordi Wild", "The Wild Project", 150, 2023));
        agregarPodcastSiNoExiste(listaPodcasts, new Podcast("Joe garcia", "JRE Clips", 60, 2024));
        
        //PUNTO 5 
        System.out.println("PELICULAS ");
        for (Pelicula p : listaPeliculas) {
            System.out.println(p.obtenerResumen());
            p.iniciarReproduccion();
            System.out.println("-----------------");
        }
        
        System.out.println("\n PODCASTS ");
        for (Podcast pod : listaPodcasts) {
            System.out.println(pod.obtenerResumen());
            pod.iniciarReproduccion();
            System.out.println("-------------------");
        }
        
        //  PUNTO 6 
        System.out.println("\n METODOS SOBRECARGADOS ");
        if (!listaPeliculas.isEmpty()) {
            Pelicula peliculaEjemplo = listaPeliculas.get(0);
            
            System.out.println("Probando metodos sobrecargados con: " + peliculaEjemplo.getTitulo());
            peliculaEjemplo.configurarVisualizacion();                          
            peliculaEjemplo.configurarVisualizacion("4K");                       
            peliculaEjemplo.configurarVisualizacion(1080, "Español");            
        }
    }
    
    
    public static void agregarPeliculaSiNoExiste(ArrayList<Pelicula> lista, Pelicula nueva) {
        boolean existe = false;
        for (Pelicula p : lista) {
            if (p.getTitulo().equals(nueva.getTitulo())) {
                existe = true;
                System.out.println("La película '" + nueva.getTitulo() + "' ya existe. No se agregó.");
                break;
            }
        }
        if (!existe) {
            lista.add(nueva);
            System.out.println("Pelicula agregada: " + nueva.getTitulo());
        }
    }
    
    
    public static void agregarPodcastSiNoExiste(ArrayList<Podcast> lista, Podcast nuevo) {
        boolean existe = false;
        for (Podcast p : lista) {
            if (p.getTitulo().equals(nuevo.getTitulo())) {
                existe = true;
                System.out.println("El podcast '" + nuevo.getTitulo() + "' ya existe. No se agregó.");
                break;
            }
        }
        if (!existe) {
            lista.add(nuevo);
            System.out.println("Podcast agregado: " + nuevo.getTitulo());
        }
    }
}