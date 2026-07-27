package ejercicio2;

public class CalculadorEnvio {

    public double calcularCosto(Pedido pedido, IEstrategiaEnvio metodoEnvio) {
        return metodoEnvio.calcularCosto(pedido.peso);
    }
}