package arenaclandestina.estrategia;

import arenaclandestina.modelo.Modalidad;
import java.util.ArrayList;
import java.util.List;

public final class CatalogoEstrategias {
    private CatalogoEstrategias() {
    }

    public static List<EstrategiaPuntaje> puntajes() {
        return List.of(new PuntajeClasico(), new PuntajeLiga());
    }

    public static List<CriterioDesempate> criterios(Modalidad modalidad) {
        List<CriterioDesempate> disponibles = new ArrayList<>();
        disponibles.add(new EnfrentamientoDirecto());
        disponibles.add(new SonnebornBerger());
        disponibles.add(new DiferenciaTableros());
        return disponibles.stream().filter(c -> c.aplicaA(modalidad)).toList();
    }

    public static EstrategiaPuntaje buscarPuntaje(String clave) {
        return puntajes().stream()
            .filter(p -> p.getClave().equals(clave))
            .findFirst()
            .orElseGet(PuntajeClasico::new);
    }

    public static CriterioDesempate buscarCriterio(String clave) {
        return new CatalogoEstrategias().todosLosCriterios().stream()
            .filter(c -> c.getClave().equals(clave))
            .findFirst()
            .orElseGet(SonnebornBerger::new);
    }

    public static List<EstrategiaExportacion> exportadores() {
        return List.of(new ExportadorTxt(), new ExportadorCsv());
    }

    private List<CriterioDesempate> todosLosCriterios() {
        return List.of(new EnfrentamientoDirecto(), new SonnebornBerger(), new DiferenciaTableros());
    }
}
