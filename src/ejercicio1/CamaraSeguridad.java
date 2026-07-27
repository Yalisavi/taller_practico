package ejercicio1;

public class CamaraSeguridad implements IConectable, ICamaraStream {
    @Override
    public void encender() {
        System.out.println("La cámara se ha encendido.");
    }
 
    @Override
    public void apagar() {
    System.out.println("La cámara se ha apagado.");
    }

     @Override
    public void transmitirVideo() {
        System.out.println("Transmitiendo video en vivo...");
        
    }
}