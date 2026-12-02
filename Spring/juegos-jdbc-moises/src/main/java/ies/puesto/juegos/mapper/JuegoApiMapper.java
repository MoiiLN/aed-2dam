package ies.puesto.juegos.mapper;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.ResumenCategoria;

import java.util.ArrayList;
import java.util.List;


public final class JuegoApiMapper {
    private JuegoApiMapper() {}

    public static DatosJuego toDomain(JuegoRequest request) {
        return new DatosJuego(request.nombre(), request.categoria(), request.minJugadores(), request.maxJugadores(), request.precioCentimos(), request.duracionMinutos());
    }

    public static JuegoResponse toApi(Juego juego) {
        return new JuegoResponse(juego.getIdentificador(), juego.getTitulo(), juego.getGenero(), juego.getCosteEnCentimos(), juego.getJugadoresMinimos(), juego.getJugadoresMaximos(), juego.getMinutosDePartida());
    }

    public static List<JuegoResponse> toResponses(List<Juego> juegos) { // Added
        List<JuegoResponse> listResponse = new ArrayList<>();
        for (Juego juego : juegos) {
            listResponse.add(new JuegoResponse(juego.getIdentificador(), juego.getTitulo(), juego.getGenero(), juego.getCosteEnCentimos(), juego.getJugadoresMinimos(), juego.getJugadoresMaximos(), juego.getMinutosDePartida()));
        }
        return listResponse;
    }

    public static ResumenCategoriaResponse toApi(ResumenCategoria resumen) {
        return new ResumenCategoriaResponse(resumen.genero(), resumen.totalJuegos());
    }

    public static List<ResumenCategoriaResponse> toListApi(List<ResumenCategoria> resumenes) { // Added
        List<ResumenCategoriaResponse> responses = new ArrayList<>();
        for (ResumenCategoria resumen : resumenes) {
            responses.add(new ResumenCategoriaResponse(resumen.genero(), resumen.totalJuegos()));
        }
        return responses;
    }
}