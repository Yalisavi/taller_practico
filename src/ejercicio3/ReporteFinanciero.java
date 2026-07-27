package ejercicio3;

public class ReporteFinanciero implements IExportablePDF, IImprimible {

    @Override
    public void exportarPDF() {
        System.out.println("Exportando Reporte Financiero a PDF...");
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimiendo Reporte Financiero...");
    }
}