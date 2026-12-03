package usuarios;

import contenidos.Contenido;

public class Suscriptor extends Cuenta {
    private Contenido contenidoActual;
    private boolean premium;
    private int numReportes;

    public Suscriptor(String nombreUsuario, String contrasenya, int anyoNacimiento, Contenido contenidoActual, boolean premium, int numReportes) {
        super(nombreUsuario, contrasenya, anyoNacimiento);
        this.contenidoActual = contenidoActual;
        this.premium = premium;
        this.numReportes = numReportes;
    }

    public Suscriptor() {
    }

    public Contenido getContenidoActual() {
        return contenidoActual;
    }

    public void setContenidoActual(Contenido contenidoActual) {
        this.contenidoActual = contenidoActual;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public int getNumReportes() {
        return numReportes;
    }

    public void setNumReportes(int numReportes) {
        this.numReportes = numReportes;
    }

    public boolean puedeVerContenido() {
        return !this.contenidoActual.isPremium() ||
                (this.contenidoActual.isPremium() && this.premium);
    }

    public String toString() {
        return "Suscriptor " + super.toString();
    }
}
