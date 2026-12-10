package ies.puesto.juegos.mapper;

import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.ArrayList;
import java.util.List;

public final class JuegoEntityOrmMapper {
    private JuegoEntityOrmMapper() {
    }

    public static Juego toDomain(JuegoEntityOrm entity) {
        return new Juego(entity.getIdFila(), entity.getNombreFila(), entity.getCategoriaFila(), entity.getPrecioFila(), entity.getMinJugadoresFila(), entity.getMaxJugadoresFila(), entity.getDuracionFila());
    }

    public static JuegoEntityOrm toEntity(DatosJuego datos){
        return new JuegoEntityOrm(0, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
    }

    public static List<Juego> toJuegos(List<JuegoEntityOrm> list) {
        List<Juego> juegos = new ArrayList<>();
        for (JuegoEntityOrm orm : list) {
            juegos.add(new Juego(orm.getIdFila(), orm.getNombreFila(), orm.getCategoriaFila(), orm.getPrecioFila(), orm.getMinJugadoresFila(), orm.getMaxJugadoresFila(), orm.getDuracionFila()));
        }
        return juegos;
    }
}
