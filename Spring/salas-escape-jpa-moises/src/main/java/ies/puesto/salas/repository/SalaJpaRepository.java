package ies.puesto.salas.repository;

import ies.puesto.salas.entity.SalaEntity;
import ies.puesto.salas.mapper.SalaApiMapper;
import ies.puesto.salas.mapper.SalaDominioMapper;
import ies.puesto.salas.mapper.SalaEntityMapper;
import ies.puesto.salas.model.DatosSala;
import ies.puesto.salas.model.Sala;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("salasJpaRepository")
public class SalaJpaRepository implements ISalaRepository {
    private final SalaSpringDataRepository jpa;

    public SalaJpaRepository(SalaSpringDataRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Sala> listar() {
        List<SalaEntity> listEntity = jpa.findAll();
        return SalaEntityMapper.toDomains(listEntity);
    }

    @Override
    public Optional<Sala> buscarPorId(long id) {
        Optional<SalaEntity> entityOptional = jpa.findById(id);
        if (entityOptional.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(SalaEntityMapper.toDomain(entityOptional.get()));
    }

    @Override
    public long crear(DatosSala datos) {
        SalaEntity entity = SalaEntityMapper.toEntity(datos);
        SalaEntity entityCreated = jpa.save(entity);
        return entityCreated.getId();
    }

    @Override
    public Optional<Sala> actualizar(long id, DatosSala datos) {
        SalaEntity entityActualizada = jpa.save(SalaEntityMapper.toEntity(datos));
        entityActualizada.setId(id);
        return Optional.of(SalaEntityMapper.toDomain(entityActualizada));
    }

    @Override
    public boolean eliminar(long id) {
        if (buscarPorId(id).isEmpty()) {
            return false;
        }
        jpa.deleteById(id);
        return true;
    }

    @Override
    public List<Sala> buscarPorNombre(String texto) {
        return SalaEntityMapper.toDomains(jpa.buscarPorNombreLiteral(texto));
    }

    @Override
    public List<Sala> buscarPorTematicaYDuracion(String tematica, int maxMinutos) {
        return SalaEntityMapper.toDomains(jpa.buscarPorTematicaYDuracion(tematica, maxMinutos));
    }

    @Override
    public Optional<Sala> buscarMasBarataParaGrupo(int jugadores, int maxMinutos) {
        List<SalaEntity> listEntities = jpa.buscarCandidatosParaGrupo(jugadores, maxMinutos, PageRequest.of(0, 1));
        if (listar().isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(SalaEntityMapper.toDomain(listEntities.getFirst()));
    }
}
