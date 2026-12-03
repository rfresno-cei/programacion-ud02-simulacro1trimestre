package contenidos;

public class Serie extends Contenido {
    private int numTemporadas;
    private int episodiosPorTemporada;
    private boolean enEmision;

    public Serie(String titulo, int anyoLanzamiento, int duracionMinutos, boolean premium, int numTemporadas, int episodiosPorTemporada, boolean enEmision) {
        super(titulo, anyoLanzamiento, duracionMinutos, premium);
        this.numTemporadas = numTemporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
        this.enEmision = enEmision;
    }

    public Serie() {
    }

    public int getNumTemporadas() {
        return numTemporadas;
    }

    public void setNumTemporadas(int numTemporadas) {
        this.numTemporadas = numTemporadas;
    }

    public int getEpisodiosPorTemporada() {
        return episodiosPorTemporada;
    }

    public void setEpisodiosPorTemporada(int episodiosPorTemporada) {
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    public boolean isEnEmision() {
        return enEmision;
    }

    public void setEnEmision(boolean enEmision) {
        this.enEmision = enEmision;
    }

    public int getTotalEpisodios() {
        return this.numTemporadas * this.episodiosPorTemporada;
    }

    public int calcularTiempoMaraton() {
        return this.getTotalEpisodios() * this.getDuracionMinutos();
    }

    public String toString() {
        return "[Serie] " + this.getTitulo() + " - " +
                this.numTemporadas + " temporadas";
    }
}
