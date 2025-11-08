package EjercicioN3;

public class Main {
    public static void main(String[] args) {
        Vehiculo moto = new Moto();
        moto.conducir();
        moto.cargarMercancias(50);

        Vehiculo camion = new Camion();
        camion.conducir();
        camion.cargarMercancias(1200);
    }
}
