package contenidos;

public class Pelicula extends Contenido {
    private String director;
    public enum Genero {ACCION, COMEDIA, DRAMA, CIENCIA_FICCION, TERROR}
    private Genero genero;
    private double puntuacion;

    public Pelicula(String titulo, int anyoLanzamiento, int duracionMinutos, boolean premium, String director, Genero genero, double puntuacion) {
        super(titulo, anyoLanzamiento, duracionMinutos, premium);
        this.director = director;
        this.genero = genero;
        this.puntuacion = puntuacion;
    }

    public Pelicula() {
    }

    public Pelicula(String titulo, int anyoLanzamiento, int duracionMinutos, boolean premium, String director, Genero genero) {
        super(titulo, anyoLanzamiento, duracionMinutos, premium);
        this.director = director;
        this.genero = genero;
        this.puntuacion = 5.0;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public boolean esRecomendada() {
        return this.puntuacion >= 7.5;
    }

    public String toString() {
        return "[Pelicula] " + this.getTitulo() + ", dirigida por " +
                this.director + " (" + this.puntuacion + "/10)";
    }
}
