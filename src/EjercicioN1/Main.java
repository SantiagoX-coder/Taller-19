package EjercicioN1;

public class Main {
    public static void main(String[] args) {

        GestorAutenticacion local = new GestorAutenticacion(new AutenticacionLocal());
        local.login("user", "1234");

        //GestorAutenticacion local = new GestorAutenticacion(new AutenticacionLocal());
        //local.login("Fulanitodetal", "Fulanitoelmasbacanodeaqui123");

        GestorAutenticacion oauth = new GestorAutenticacion(new AutenticacionOAuth());
        oauth.login("Sutanitodecual", "Sutanitoelmasjuiciosodealla1234");
    }
}
