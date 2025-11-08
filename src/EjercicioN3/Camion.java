package EjercicioN3;

public class Camion implements Vehiculo {
    @Override
    public void conducir() {
        System.out.println("El camión está en ruta.");
    }

    @Override
    public void cargarMercancias(double kilos) {
        System.out.println("Cargando " + kilos + " kg en el camión.");
    }
}

