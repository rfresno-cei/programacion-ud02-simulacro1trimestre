package usuarios;

public class Cuenta {
    private String nombreUsuario;
    private String contrasenya;
    private int anyoNacimiento;

    public Cuenta(String nombreUsuario, String contrasenya, int anyoNacimiento) {
        this.nombreUsuario = nombreUsuario;
        this.contrasenya = contrasenya;
        this.anyoNacimiento = anyoNacimiento;
    }

    public Cuenta() {
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenya() {
        return contrasenya;
    }

    public void setContrasenya(String contrasenya) {
        this.contrasenya = contrasenya;
    }

    public int getAnyoNacimiento() {
        return anyoNacimiento;
    }

    public void setAnyoNacimiento(int anyoNacimiento) {
        this.anyoNacimiento = anyoNacimiento;
    }

    public boolean esMayorDeEdad() {
        return 2026 - this.anyoNacimiento >= 18;
    }

    public boolean contrasenyaSegura() {
        return this.contrasenya.length() > 10;
    }

    public String toString() {
        return "@" + this.nombreUsuario;
    }
}
