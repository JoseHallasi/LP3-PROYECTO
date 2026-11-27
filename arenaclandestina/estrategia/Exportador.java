package arenaclandestina.estrategia;

import arenaclandestina.modelo.Torneo;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class Exportador {
    private EstrategiaExportacion estrategia;

    public void setEstrategia(EstrategiaExportacion estrategia) {
        this.estrategia = estrategia;
    }

    public void exportar(Torneo torneo, File archivo) throws Exception {
        if (estrategia == null) estrategia = new ExportadorTxt();
        Files.writeString(archivo.toPath(), estrategia.formatear(torneo),
            StandardCharsets.UTF_8);
    }
}
