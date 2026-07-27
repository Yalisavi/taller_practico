package ejercicio3;

import java.util.List;

public class ProcesadorLoteExportacion {

    public void procesarLote(List<IExportablePDF> documentos) {
        for (IExportablePDF documento : documentos) {
            documento.exportarPDF();
        }
    }
}