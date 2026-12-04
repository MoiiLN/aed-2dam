package ies.puesto.juegos.mapper;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

public final class JuegoApiMapper {
    private JuegoApiMapper() {
    }

    public static DatosJuego toDomain(JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public static JuegoResponse toApi(Juego juego) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
