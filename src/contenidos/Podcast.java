package contenidos;

public class Podcast extends Contenido {
    private String presentador;
    private String tematica;
    private int numInvitados;

    public Podcast(String titulo, int anyoLanzamiento, int duracionMinutos, boolean premium, String presentador, String tematica, int numInvitados) {
        super(titulo, anyoLanzamiento, duracionMinutos, premium);
        this.presentador = presentador;
        this.tematica = tematica;
        this.numInvitados = numInvitados;
    }

    public Podcast() {
    }

    public String getPresentador() {
        return presentador;
    }

    public void setPresentador(String presentador) {
        this.presentador = presentador;
    }

    public String getTematica() {
        return tematica;
    }

    public void setTematica(String tematica) {
        this.tematica = tematica;
    }

    public int getNumInvitados() {
        return numInvitados;
    }

    public void setNumInvitados(int numInvitados) {
        this.numInvitados = numInvitados;
    }

    public int calcularDuracionConAnuncios(int numAnuncios, int minutosPorAnuncio) {
        return numAnuncios * minutosPorAnuncio + this.getDuracionMinutos();
    }

    public boolean tieneTertulia() {
        return this.numInvitados > 2;
    }

    public String toString() {
        return "[Podcast] " + this.getTitulo() + ", con " +
                this.presentador;
    }
}
