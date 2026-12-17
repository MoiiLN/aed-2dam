package ies.puesto.salas.mapper;

import ies.puesto.salas.entity.SalaEntity;
import ies.puesto.salas.model.DatosSala;
import ies.puesto.salas.model.Sala;

import java.util.ArrayList;
import java.util.List;

public final class SalaEntityMapper {

    private SalaEntityMapper() {
    }

    public static SalaEntity toEntity(DatosSala datos) {
        return new SalaEntity(datos.nombreSolicitado(), datos.tematicaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
    }

    public static Sala toDomain(SalaEntity entity) {
        return new Sala(entity.getId(), entity.getNombre(), entity.getTematica(), entity.getPrecioCentimos(), entity.getMinJugadores(), entity.getMaxJugadores(), entity.getDuracionMinutos());
    }

    public static List<Sala> toDomains(List<SalaEntity> entities) { // Added
        List<Sala> salas = new ArrayList<>();
        for (SalaEntity entity : entities) {
            salas.add(new Sala(entity.getId(), entity.getNombre(), entity.getTematica(), entity.getPrecioCentimos(), entity.getMinJugadores(), entity.getMaxJugadores(), entity.getDuracionMinutos()));
        }
        return salas;
    }

    public static void actualizarEntidad(SalaEntity entidad, DatosSala datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
