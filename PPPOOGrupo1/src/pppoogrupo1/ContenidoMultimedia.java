/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pppoogrupo1;

import java.util.Objects;

/**
 *
 * @author sergio martinez y camilo londoño
 */
public abstract class ContenidoMultimedia {
    String titulo;                        //-----------> atributos
    int duracionMinutos;
    int anioLanzamiento;
    
    public abstract void iniciarReproduccion(); //-------> metodo abstacto
    public String obtenerResumen(String titulo,int anioLanzamiento){//------> metodo concreto
         return "Titulo: "+ titulo+ "Año de lanzamiento: " + anioLanzamiento;
     }

    public ContenidoMultimedia() {
    }

    public ContenidoMultimedia(String titulo, int duracionMinutos, int anioLanzamiento) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 47 * hash + Objects.hashCode(this.titulo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ContenidoMultimedia other = (ContenidoMultimedia) obj;
        return Objects.equals(this.titulo, other.titulo);
    }
    
    
    
    
}
