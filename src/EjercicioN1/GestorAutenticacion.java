package EjercicioN1;

public class GestorAutenticacion {

    private ServicioAutenticacion servicio;

    public GestorAutenticacion(ServicioAutenticacion servicio) {
        this.servicio = servicio; // DIP aquí
    }

    public void login(String usuario, String clave) {
        if (servicio.autenticar(usuario, clave)) {
            System.out.println("Autenticación exitosa");
        } else {
            System.out.println("Error de autenticación");
        }
    }
}
