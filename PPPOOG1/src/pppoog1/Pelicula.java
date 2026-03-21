/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pppoog1;

/**
 *
 * @author camilo londoño y sergio martinez
 */
public class Pelicula extends ContenidoMultimedia{
     protected String director;

    @Override 
    public void iniciarReproduccion() {
        System.out.println("Cargando video y ajustando subtitulos para la pelicula..");
       
    }
    //------------------ METODOS SOBRECARGADOS-----------------------
    public void configurarVisualizacion(){
        System.out.println("Reproducienco en calidad automatica");
    }
    
    public void configurarVisualizacion(String artCalidad){
        System.out.println("Reproduciendo en calidad"+artCalidad);
    }
    public void configurarVisualizacion(int calidad,String idiomaSubtitulos){
        System.out.println("Reproduciendo en caliadad"+calidad+"p"+"con subtitulos en "+ idiomaSubtitulos);
    }
    //--------------------------------------------------------------------------
    public Pelicula() {
        super();
    }

    public Pelicula(String director) {
        this.director = director;
    }

    public Pelicula(String director, String titulo, int duracionMinutos, int anioLanzamiento) {
        super(titulo, duracionMinutos, anioLanzamiento);
        this.director = director;
    }
    
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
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

