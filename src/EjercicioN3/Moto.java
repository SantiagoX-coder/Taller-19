package EjercicioN3;

public class Moto implements Vehiculo {
    @Override
    public void conducir() {
        System.out.println("La moto está en marcha.");
    }

    @Override
    public void cargarMercancias(double kilos) {
        System.out.println("Moto: no es adecuada para cargar " + kilos + " kg.");
    }
}
