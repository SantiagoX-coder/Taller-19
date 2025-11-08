package EjercicioN2;

public class AlmacenamientoLocal implements Almacenamiento {

    @Override
    public void guardar(String nombre) {
        System.out.println("Guardando en el disco local: " + nombre);
    }

    @Override
    public void recuperar(String nombre) {
        System.out.println("Recuperando desde el disco local: " + nombre);
    }
}
