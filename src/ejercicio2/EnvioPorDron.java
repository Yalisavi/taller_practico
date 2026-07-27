package ejercicio2;

public class EnvioPorDron implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(double peso) {
        return peso * 3.0 + 15.0;
    }
}