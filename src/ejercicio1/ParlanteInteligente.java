package ejercicio1;

public class ParlanteInteligente implements IConectable, IReproductorAudio {

    @Override
    public void encender() {
        System.out.println("El parlante se ha encendido.");
    }

    @Override
    public void apagar() {
        System.out.println("El parlante se ha apagado.");
    }

    @Override
    public void reproducirMusica() {
        System.out.println("Reproduciendo música...");
    }
}