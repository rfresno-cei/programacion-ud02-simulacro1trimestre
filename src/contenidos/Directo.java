package contenidos;

public class Directo extends Contenido {
    private String streamer;
    private int espectadoresActuales;
    public enum Categoria {GAMING, JUST_CHATTING, MUSICA, DEPORTES}
    private Categoria categoria;

    public Directo(String titulo, int anyoLanzamiento, int duracionMinutos, boolean premium, String streamer, int espectadoresActuales, Categoria categoria) {
        super(titulo, anyoLanzamiento, duracionMinutos, premium);
        this.streamer = streamer;
        this.espectadoresActuales = espectadoresActuales;
        this.categoria = categoria;
    }

    public Directo() {
    }

    public String getStreamer() {
        return streamer;
    }

    public void setStreamer(String streamer) {
        this.streamer = streamer;
    }

    public int getEspectadoresActuales() {
        return espectadoresActuales;
    }

    public void setEspectadoresActuales(int espectadoresActuales) {
        this.espectadoresActuales = espectadoresActuales;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public boolean esViral() {
        return this.espectadoresActuales > 10000;
    }

    public String toString() {
        return "[Directo] " + this.getTitulo() + ", por " +
                this.streamer + " (" + this.espectadoresActuales +
                " espectadores)";
    }
}
