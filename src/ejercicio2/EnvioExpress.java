package ejercicio2;

public class EnvioExpress implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(double peso) {
        return peso * 2.5 + 5.0;
    }
}