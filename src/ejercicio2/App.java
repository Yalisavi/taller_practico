package ejercicio2;

public class App {
    public static void main(String[] args) {

        // Creo un pedido de ejemplo con 10 kg de peso
        Pedido pedido = new Pedido(10.0);

        // Calculo el costo usando la estrategia de envío Estándar
        IEstrategiaEnvio estandar = new EnvioEstandar();
        System.out.println("Costo Estandar: $" + pedido.peso + " -> " + estandar.calcularCosto(pedido.peso));

        // Calculo el costo usando la estrategia de envío Express
        IEstrategiaEnvio express = new EnvioExpress();
        System.out.println("Costo Express: " + express.calcularCosto(pedido.peso));

        // Calculo el costo usando la estrategia de envío Internacional
        IEstrategiaEnvio internacional = new EnvioInternacional();
        System.out.println("Costo Internacional: " + internacional.calcularCosto(pedido.peso));

        // Uso la clase CalculadorEnvio, que ya NO necesita if/else
        CalculadorEnvio calculador = new CalculadorEnvio();
        System.out.println("Usando CalculadorEnvio (Express): " + calculador.calcularCosto(pedido, express));

        // Punto de reflexión OCP: agrego un envío nuevo (Dron) sin tocar código existente
        IEstrategiaEnvio dron = new EnvioPorDron();
        System.out.println("Costo Por Dron: " + calculador.calcularCosto(pedido, dron));
    }
}