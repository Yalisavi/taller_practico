package ejercicio1;

public class App {
    public static void main(String[] args) {
        
        FocoInteligente foco = new FocoInteligente();
        foco.encender();
        foco.apagar();

        System.out.println("---");

        CamaraSeguridad camara = new CamaraSeguridad();
        camara.encender();
        camara.transmitirVideo();
        camara.apagar();

        System.out.println("---");

        ParlanteInteligente parlante = new ParlanteInteligente();
        parlante.encender();
        parlante.reproducirMusica();
        parlante.apagar();

        System.out.println("---");

        CamaraConParlante timbre = new CamaraConParlante();
        timbre.encender();
        timbre.transmitirVideo();
        timbre.reproducirMusica();
        timbre.apagar();
    }
}
