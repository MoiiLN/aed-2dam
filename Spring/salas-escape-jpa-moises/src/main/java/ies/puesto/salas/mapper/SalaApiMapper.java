package ies.puesto.salas.mapper;

import ies.puesto.salas.api.SalaRequest;
import ies.puesto.salas.api.SalaResponse;
import ies.puesto.salas.model.DatosSala;
import ies.puesto.salas.model.Sala;

import java.util.ArrayList;
import java.util.List;

public final class SalaApiMapper {
    private SalaApiMapper() {
    }

    public static DatosSala toDomain(SalaRequest request) {
        return new DatosSala(request.nombre(), request.tematica(), request.precioCentimos(), request.minJugadores(), request.maxJugadores(), request.duracionMinutos());
    }

    public static SalaResponse toApi(Sala sala) {
        return new SalaResponse(sala.getIdentificador(), sala.getTitulo(), sala.getTematicaDeEscape(), sala.getCosteEnCentimos(), sala.getJugadoresMinimos(), sala.getJugadoresMaximos(), sala.getMinutosDeJuego());
    }

    public static List<SalaResponse> toApis(List<Sala> salas) { // Added
        List<SalaResponse> responses = new ArrayList<>();
        for (Sala sala : salas) {
            responses.add(new SalaResponse(sala.getIdentificador(), sala.getTitulo(), sala.getTematicaDeEscape(), sala.getCosteEnCentimos(), sala.getJugadoresMinimos(), sala.getJugadoresMaximos(), sala.getMinutosDeJuego()));
        }
        return responses;
    }
}
