package ejercicio1;

public class FocoInteligente implements IConectable {
    @Override
    public void encender() {
        System.out.println("El foco se ha encendido.");
    }
 
    @Override
    public void apagar() {
        System.out.println("El foco se ha apagado.");
    }



}
