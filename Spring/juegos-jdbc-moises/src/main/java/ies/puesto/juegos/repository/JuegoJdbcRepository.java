package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.mapper.ResumenCategoriaRowMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository("juegoJdbcRepository")
public class JuegoJdbcRepository implements JuegoRepository {
    private final JdbcTemplate jdbcTemplate;
    private final AtomicLong secuencia;

    public JuegoJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        Long maxId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) FROM juegos", Long.class);
        this.secuencia = new AtomicLong(maxId);
    }

    @Override
    public List<Juego> listar() {
        String query = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos ORDER BY id";
        return jdbcTemplate.query(query, new JuegoRowMapper()).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        String query = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE id = ?";
        return jdbcTemplate.query(query, new JuegoRowMapper(), id).stream().map(JuegoEntityMapper::toDomain).findFirst();
    }

    @Override
    public Juego crear(NuevoJuego juego) {
        long id = secuencia.incrementAndGet();
        String sql = "INSERT INTO juegos (id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos) VALUES (?, ?, ?, ?, ?, ?, ?)";
        int result = jdbcTemplate.update(sql, id, juego.titulo(), juego.genero(), juego.costeEnCentimos(), juego.jugadoresMinimos(), juego.jugadoresMaximos(), juego.minutosDePartida());
        if (result > 0) {
            return new Juego(id, juego.titulo(), juego.genero(), juego.costeEnCentimos(), juego.jugadoresMinimos(), juego.jugadoresMaximos(), juego.minutosDePartida());
        }
        throw new IllegalArgumentException("No se pudo crear el juego.");
    }

    @Override
    public boolean actualizar(Juego juego) {
        String sql = "UPDATE juegos SET nombre = ?, categoria = ?, precio_centimos = ?, min_jugadores = ?, max_jugadores = ?, duracion_minutos = ? WHERE id = ?";
        int result = jdbcTemplate.update(sql, juego.getTitulo(), juego.getGenero(), juego.getCosteEnCentimos(), juego.getJugadoresMinimos(), juego.getJugadoresMaximos(), juego.getMinutosDePartida(), juego.getIdentificador());
        return result > 0;
    }

    @Override
    public boolean eliminar(long id) {
        String sql = "DELETE FROM juegos WHERE id = ?";
        int result = jdbcTemplate.update(sql, id);
        return result > 0;
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        String query = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE nombre = ?";
        return jdbcTemplate.query(query, new JuegoRowMapper(), texto).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos) {
        String query = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE precio_centimos BETWEEN ? AND ? AND duracion_minutos <= ? ORDER BY precio_centimos, id ASC";
        return jdbcTemplate.query(query, new JuegoRowMapper(), desde, hasta, maxMinutos).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public List<Juego> buscarParaGrupo(int jugadores) {
        String query = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE min_jugadores <= ? AND max_jugadores >= ? ORDER BY duracion_minutos, id ASC";
        return jdbcTemplate.query(query, new JuegoRowMapper(), jugadores, jugadores).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Juego> buscarMasCortoDeCategoria(String categoria) {
        String query = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE categoria = ? ORDER BY duracion_minutos ASC, id ASC LIMIT 1";
        return jdbcTemplate.query(query, new JuegoRowMapper(), categoria).stream().map(JuegoEntityMapper::toDomain).findFirst();
    }

    @Override
    public List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo) {
        String query = "SELECT categoria, COUNT(*) as total FROM juegos GROUP BY categoria HAVING COUNT(*) >= ? ORDER BY total DESC, categoria ASC";
        return jdbcTemplate.query(query, new ResumenCategoriaRowMapper(), minimo);
    }
}
