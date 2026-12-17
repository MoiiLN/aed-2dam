package ies.puesto.salas.repository;

import ies.puesto.salas.entity.SalaEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


/**
 * Nota: Construye las query para cada una de las operaciones de busqueda especificas
 */

public interface SalaSpringDataRepository extends JpaRepository<SalaEntity, Long> {

    @Query("SELECT s FROM SalaEntity s WHERE s.nombre = :nombre ORDER BY s.id")
    List<SalaEntity> buscarPorNombreLiteral(@Param("nombre") String texto);

    @Query("SELECT s FROM SalaEntity s WHERE s.tematica = :tematica AND s.duracionMinutos <= :maxMinutos ORDER BY s.duracionMinutos, s.id")
    List<SalaEntity> buscarPorTematicaYDuracion(@Param("tematica") String tematica, @Param("maxMinutos") int maxMinutos);

    // Una sala admite al grupo si alcanza el mínimo y no supera el máximo. Las dos comparaciones deben aplicarse en SQL. Entre las que admiten al grupo y tienen una duración menor o igual que el máximo, devuelve la de menor precio. Si hay empate, devuelve la de menor ID. La consulta debe entregar como máximo una fila.
    @Query("SELECT s FROM SalaEntity s WHERE s.minJugadores >= :jugadores AND s.maxJugadores <= :jugadores AND s.duracionMinutos <= : maxMinutos ORDER BY s.precioCentimos, s.id")
    List<SalaEntity> buscarCandidatosParaGrupo(@Param("jugadores") int jugadores, @Param("maxMinutos") int maxMinutos, @Param("pagina") Pageable pagina);

    @Query("DELETE FROM SalaEntity s WHERE s.id =: id")
    @Modifying
    int eliminarPorId(long id);
}
