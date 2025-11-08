package EjercicioN2;

public class GestorArchivos {

    private Almacenamiento almacenamiento;

    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento; // DIP
    }

    public void guardar(String nombre) {
        almacenamiento.guardar(nombre);
    }

    public void recuperar(String nombre) {
        almacenamiento.recuperar(nombre);
    }
}

