package ejercicio1;

public class CamaraConParlante implements IConectable, ICamaraStream, IReproductorAudio {

    @Override
    public void encender() {
        System.out.println("El timbre inteligente se ha encendido.");
    }

    @Override
    public void apagar() {
        System.out.println("El timbre inteligente se ha apagado.");
    }

    @Override
    public void transmitirVideo() {
        System.out.println("Transmitiendo video del timbre...");
    }

    @Override
    public void reproducirMusica() {
        System.out.println("Reproduciendo audio del visitante...");
    }
}