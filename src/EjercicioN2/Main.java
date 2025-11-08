package EjercicioN2;

public class Main {
    public static void main(String[] args) {

        GestorArchivos gestor = new GestorArchivos(new AlmacenamientoLocal());
        gestor.guardar("documento.txt");
        gestor.recuperar("documento.txt");

        gestor = new GestorArchivos(new AlmacenamientoNube());
        gestor.guardar("foto.png");
        gestor.recuperar("foto.png");
    }
}
