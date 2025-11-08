package EjercicioN1;

public class AutenticacionLocal implements ServicioAutenticacion {

    @Override
    public boolean autenticar(String usuario, String clave) {
        return usuario.equals("user") && clave.equals("1234");
    }
}
