package ejercicio2;

public class EnvioInternacional implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(double peso) {
        return peso * 5.0 + 20.0;
    }
}