/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pppoog1;


 /**
 *
 * @author sergio martinez y camilo londoño
 */
public class Podcast extends ContenidoMultimedia{
    String anfitrion;

    public Podcast() {
        super();
    }

    public Podcast(String anfitrion) {
        this.anfitrion = anfitrion;
    }

    public Podcast(String anfitrion, String titulo, int duracionMinutos, int anioLanzamiento) {
        super(titulo, duracionMinutos, anioLanzamiento);
        this.anfitrion = anfitrion;
    }

    @Override
    public void iniciarReproduccion() {
        System.out.println("Conectando al servidor de audio y preparando el episodio del podcast");

    }

    public String getAnfitrion() {
        return anfitrion;
    }

    public void setAnfitrion(String anfitrion) {
        this.anfitrion = anfitrion;
    }
    @Override 
    public String getTitulo() {
        return titulo;
    }
    @Override 
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    
    
    
}

