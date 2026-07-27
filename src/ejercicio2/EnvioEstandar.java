package ejercicio2;

public class EnvioEstandar implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(double peso) {
        return peso * 1.5;
    }
}