package EjercicioN1;

public class AutenticacionOAuth implements ServicioAutenticacion {

    @Override
    public boolean autenticar(String usuario, String clave) {
        return clave.startsWith("oauth_");
    }
}
