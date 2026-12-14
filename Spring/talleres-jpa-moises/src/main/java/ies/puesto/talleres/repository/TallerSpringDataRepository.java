package ies.puesto.talleres.repository;

import ies.puesto.talleres.entity.TallerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;


/**
 * Nota: Construye las query para cada una de las operaciones de busqueda especificas
 * TallerSpringDataRepository
 */

public interface TallerSpringDataRepository extends JpaRepository<TallerEntity, Long> {

    @Query("SELECT t FROM TallerEntity t WHERE LOWER(t.nombre) = LOWER(:nombre)")
    List<TallerEntity> buscarPorNombreLiteral(@Param("nombre") String texto);

    @Query("SELECT t FROM TallerEntity t WHERE t.categoria = :categoria AND t.duracionMinutos <= :maxMinutos")
    List<TallerEntity> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    @Query("SELECT t FROM TallerEntity t WHERE t.minParticipantes <= :participantes AND t.maxParticipantes >= :participantes AND t.duracionMinutos <= :maxMinutos ORDER BY t.precioCentimos ASC, t.id ASC")
    List<TallerEntity> buscarCandidatosParaGrupo(int participantes, int maxMinutos);

    @Query("SELECT t FROM TallerEntity t WHERE t.minParticipantes <= :participantes AND t.maxParticipantes >= :participantes AND t.duracionMinutos <= :maxMinutos ORDER BY t.precioCentimos ASC, t.id ASC")
    Optional<TallerEntity> buscarMasBaratoParaGrupo(@Param("participantes") int participantes, @Param("maxMinutos") int maxMinutos);

    @Query("DELETE FROM TallerEntity t WHERE t.id = :id")
    int eliminarPorId(@Param("id") long id);
}
