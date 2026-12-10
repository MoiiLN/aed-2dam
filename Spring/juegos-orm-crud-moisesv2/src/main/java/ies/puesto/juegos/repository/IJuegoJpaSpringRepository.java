package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IJuegoJpaSpringRepository extends JpaRepository<JuegoEntityOrm, Long> {
    List<JuegoEntityOrm> findByNombreFila(String nombre);

    @Query("SELECT j FROM JuegoEntityOrm j WHERE lower(j.nombreFila) = lower(:nombre)")
    List<JuegoEntityOrm> findByNombre(@Param("nombre") String nombre);

     @Query("SELECT j FROM JuegoEntityOrm j WHERE j.categoriaFila = :categoria AND j.duracionFila <= :duracionFila ORDER BY j.duracionFila ASC")
     List<JuegoEntityOrm> findByCategoriaYDuracion(@Param("categoria") String categoria, @Param("duracionFila") int duracionFila);
     // Busca juegos de la categoría exacta cuya duración sea menor o igual que el máximo. Ordena por duración ascendente y, en caso de empate, por ID ascendente.

//     @Query("SELECT j FROM juegos j WHERE j.maxJugadores <= :jugadores AND j.maxJugadores <= :jugadores AND j.duracionFila <= :maxMinutos")
//    Optional<JuegoEntityOrm> findByMasBaratoParaGrupo(@Param("jugadores") int jugadores, @Param("maxMinutos") int maxMinutos);
}