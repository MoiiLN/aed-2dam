package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository("juegosJdbcRepository")
public class JuegoJdbcRepository implements IJuegoRepository {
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
    public long crear(DatosJuego datos) {
        long id = secuencia.incrementAndGet();
        String sql = "INSERT INTO juegos (id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos) VALUES (?, ?, ?, ?, ?, ?, ?)";
        int result = jdbcTemplate.update(sql, id, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
        if (result > 0) {
            return id;
        }
        throw new IllegalArgumentException("No se pudo crear el juego.");
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        String sql = "UPDATE juegos SET nombre = ?, categoria = ?, precio_centimos = ?, min_jugadores = ?, max_jugadores = ?, duracion_minutos = ? WHERE id = ?";
        int result = jdbcTemplate.update(sql, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada(), id
        );
        if (result == 0) {
            return Optional.empty();
        }
        Juego juego = new Juego(
                id,
                datos.nombreSolicitado(),
                datos.categoriaSolicitada(),
                datos.precioSolicitado(),
                datos.minJugadoresSolicitado(),
                datos.maxJugadoresSolicitado(),
                datos.duracionSolicitada()
        );
        return Optional.of(juego);
    }

    @Override
    public boolean eliminar(long id) {
        String sql = "DELETE FROM juegos WHERE id = ?";
        int result = jdbcTemplate.update(sql, id);
        return result > 0;
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE instr(nombre, ?) > 0 ORDER BY id ASC";
        return jdbcTemplate.query(sql, new JuegoRowMapper(), texto).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE categoria = ? AND duracion_minutos <= ? ORDER BY duracion_minutos ASC, id ASC";
        return jdbcTemplate.query(sql, new JuegoRowMapper(), categoria, maxMinutos).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        String sql = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE min_jugadores <= ? AND max_jugadores >= ? AND duracion_minutos <= ? ORDER BY precio_centimos ASC, id ASC LIMIT 1";
        return jdbcTemplate.query(sql, new JuegoRowMapper(), jugadores, jugadores, maxMinutos).stream().map(JuegoEntityMapper::toDomain).findFirst();
    }
}
