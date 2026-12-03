package usuarios;

import contenidos.Contenido;

public class Moderador extends Cuenta {
    private int nivelAcceso;

    public Moderador(String nombreUsuario, String contrasenya, int anyoNacimiento, int nivelAcceso) {
        super(nombreUsuario, contrasenya, anyoNacimiento);
        this.nivelAcceso = nivelAcceso;
    }

    public Moderador() {
    }

    public int getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNivelAcceso(int nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }

    public void asignarContenido(Suscriptor suscriptor, Contenido contenido) {
        suscriptor.setContenidoActual(contenido);
    }

    public void banearContenido(Suscriptor suscriptor) {
        suscriptor.setContenidoActual(null);
        suscriptor.setNumReportes(suscriptor.getNumReportes() + 1);
    }

    public String toString() {
        return "Moderador " + super.toString() +
                " (Nivel " + this.nivelAcceso + ")";
    }
}
