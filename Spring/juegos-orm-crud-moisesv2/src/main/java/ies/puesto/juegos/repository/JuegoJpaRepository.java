package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.mapper.JuegoEntityOrmMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository("juegoJpaRepository")
@Transactional(readOnly = true)
public class JuegoJpaRepository implements IJuegoRepository {

    private final IJuegoJpaSpringRepository jpaRepository;

    public JuegoJpaRepository(IJuegoJpaSpringRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public List<Juego> listar() {
        List<JuegoEntityOrm> list = jpaRepository.findAll();
        List<Juego> juegos = new ArrayList<>();
        for (JuegoEntityOrm entity : list) {
            juegos.add(JuegoEntityOrmMapper.toDomain(entity));
        }
        return juegos;
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        Optional<JuegoEntityOrm> result = jpaRepository.findById(id);
        if (result.isPresent()) {
            return Optional.of(JuegoEntityOrmMapper.toDomain(result.get()));
        }
        return Optional.empty();
    }

    @Override
    @Transactional()
    public long crear(DatosJuego datos) {
        JuegoEntityOrm juegoOrm = JuegoEntityOrmMapper.toEntity(datos);
        JuegoEntityOrm juegoCreado = jpaRepository.save(juegoOrm);
        return juegoCreado.getIdFila();
    }

    @Override
    @Transactional()
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        JuegoEntityOrm juegoOrm = JuegoEntityOrmMapper.toEntity(datos);
        juegoOrm.setIdFila(id);
        if (buscarPorId(id).isEmpty()) {
            return Optional.empty();
        }
        JuegoEntityOrm juegoActualizado = jpaRepository.save(juegoOrm);
        Juego juego = JuegoEntityOrmMapper.toDomain(juegoActualizado);
        return Optional.of(juego);
    }

    @Override
    @Transactional()
    public boolean eliminar(long id) {
        if (buscarPorId(id).isEmpty()) {
            return false;
        }
        jpaRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        return JuegoEntityOrmMapper.toJuegos(jpaRepository.findByNombre(texto.toLowerCase()));
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        return JuegoEntityOrmMapper.toJuegos(jpaRepository.findByCategoriaYDuracion(categoria, maxMinutos));
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
//        Optional<JuegoEntityOrm> juegoOrm = jpaRepository.findByMasBaratoParaGrupo(jugadores, maxMinutos);
//        if (juegoOrm.isEmpty()) {
//            return Optional.empty();
//        }
//        return Optional.of(JuegoEntityOrmMapper.toDomain(juegoOrm.get()));
        return Optional.empty();
    }


//    private final IJuegoJpaSpringRepository jpaSpring;
//
//    public JuegoJpaRepository(IJuegoJpaSpringRepository jpaSpring) {
//        this.jpaSpring = jpaSpring;
//    }
//
//    @Override
//    public List<Juego> listar() {
//        List<JuegoEntityOrm> listEntityOrm = jpaSpring.findAll();
//        return listEntityOrm.stream().map(JuegoEntityOrmMapper::toDomain).toList();
//    }
//
//    @Override
//    public Optional<Juego> buscarPorId(long id) {
//        throw new UnsupportedOperationException("Pendiente de implementar");
//    }
//
//    @Override
//    public long crear(DatosJuego datos) {
//        throw new UnsupportedOperationException("Pendiente de implementar");
//    }
//
//    @Override
//    public Optional<Juego> actualizar(long id, DatosJuego datos) {
//        throw new UnsupportedOperationException("Pendiente de implementar");
//    }
//
//    @Override
//    public boolean eliminar(long id) {
//        throw new UnsupportedOperationException("Pendiente de implementar");
//    }
//
//    @Override
//    public List<Juego> buscarPorNombre(String texto) {
//        List<JuegoEntityOrm> listEntityOrm = jpaSpring.findByNombreFila(texto);
//        return listEntityOrm.stream().map(JuegoEntityOrmMapper::toDomain).toList();
//    }
//
//    @Override
//    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
//        throw new UnsupportedOperationException("Pendiente de implementar");
//    }
//
//    @Override
//    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
//        throw new UnsupportedOperationException("Pendiente de implementar");
//    }
}
