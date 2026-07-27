package ejercicio3;

public class DiplomaCertificado implements IImprimible, IExportablePDF {

    @Override
    public void imprimir() {
        System.out.println("Imprimiendo Diploma...");
    }

    @Override
    public void exportarPDF() {
        System.out.println("Exportando Diploma a PDF...");
    }
}