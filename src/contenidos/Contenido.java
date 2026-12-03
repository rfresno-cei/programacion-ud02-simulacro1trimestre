package contenidos;

public class Contenido {
    private String titulo;
    private int anyoLanzamiento;
    private int duracionMinutos;
    private boolean premium;

    public Contenido(String titulo, int anyoLanzamiento, int duracionMinutos, boolean premium) {
        this.titulo = titulo;
        this.anyoLanzamiento = anyoLanzamiento;
        this.duracionMinutos = duracionMinutos;
        this.premium = premium;
    }

    public Contenido() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnyoLanzamiento() {
        return anyoLanzamiento;
    }

    public void setAnyoLanzamiento(int anyoLanzamiento) {
        this.anyoLanzamiento = anyoLanzamiento;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public double getDuracionHoras() {
        return (double) this.duracionMinutos / 60;
    }

    public boolean esNovedad() {
        // return this.anyoLanzamiento >= 2025;
        return this.anyoLanzamiento == 2025 ||
                this.anyoLanzamiento == 2026;
    }

    public String toString() {
        return "[Contenido] " + this.titulo + " (" +
                this.anyoLanzamiento + ")";
    }
}
