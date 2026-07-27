package ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        // Creo los documentos de ejemplo
        ReporteFinanciero reporte = new ReporteFinanciero();
        DiplomaCertificado diploma = new DiplomaCertificado();
        LogAuditoria log = new LogAuditoria();

        // Pruebo cada uno individualmente
        reporte.exportarPDF();
        reporte.imprimir();

        diploma.exportarPDF();
        diploma.imprimir();

        log.exportarJSON();

        System.out.println("--- Procesando lote de PDFs ---");

        // Armo una lista solo con los documentos que saben exportarse a PDF
        List<IExportablePDF> documentosPDF = new ArrayList<>();
        documentosPDF.add(reporte);
        documentosPDF.add(diploma);

        ProcesadorLoteExportacion procesador = new ProcesadorLoteExportacion();
        procesador.procesarLote(documentosPDF);
    }
}