package EjercicioN2;

public class AlmacenamientoNube implements Almacenamiento {

    @Override
    public void guardar(String nombre) {
        System.out.println("Subiendo archivo a la nube: " + nombre);
    }

    @Override
    public void recuperar(String nombre) {
        System.out.println("Descargando archivo de la nube: " + nombre);
    }
}
