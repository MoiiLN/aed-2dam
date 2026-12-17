package ies.puesto.talleres.repository;

import ies.puesto.talleres.entity.TallerEntity;
import ies.puesto.talleres.mapper.TallerEntityMapper;
import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.PageRequest;
import java.util.List;
import java.util.Optional;

@Repository("tallerJpaRepository")
public class TallerJpaRepository implements ITallerRepository {

    private final TallerSpringDataRepository entidades;

    public TallerJpaRepository(TallerSpringDataRepository entidades) {
        this.entidades = entidades;
    }

    @Override
    public List<Taller> listar() {
        List<TallerEntity> entities = entidades.findAll();
        return TallerEntityMapper.toDomains(entities);
    }

    @Override
    public Optional<Taller> buscarPorId(long id) {
        Optional<TallerEntity> entityOptional = entidades.findById(id);
        if (entityOptional.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(TallerEntityMapper.toDomain(entityOptional.get()));
    }

    @Override
    public long crear(DatosTaller datos) {
        TallerEntity entity = TallerEntityMapper.toEntity(datos);
        TallerEntity entityCreated = entidades.save(entity);
        return entityCreated.getId();
    }

    @Override
    public Optional<Taller> actualizar(long id, DatosTaller datos) {
        TallerEntity tallerEntity = TallerEntityMapper.toEntity(datos);
        tallerEntity.setId(id);
        if (buscarPorId(id).isEmpty()) {
            return Optional.empty();
        }
        TallerEntity tallerActualizado = entidades.save(tallerEntity);
        Taller taller = TallerEntityMapper.toDomain(tallerActualizado);
        return Optional.of(taller);
    }

    @Override
    public boolean eliminar(long id) {
        if (buscarPorId(id).isEmpty()) {
            return false;
        }
        entidades.eliminarPorId(id);
        return true;
    }

    @Override
    public List<Taller> buscarPorNombre(String texto) {
        return TallerEntityMapper.toDomains(entidades.buscarPorNombreLiteral(texto));
    }

    @Override
    public List<Taller> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        return TallerEntityMapper.toDomains(entidades.buscarPorCategoriaYDuracion(categoria, maxMinutos));
    }

    @Override
    public Optional<Taller> buscarMasBaratoParaGrupo(int participantes, int maxMinutos) {
        List<TallerEntity> candidatos = entidades.buscarCandidatosParaGrupo(
                participantes,
                maxMinutos,
                PageRequest.of(0, 1)
        );
        if (candidatos.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(TallerEntityMapper.toDomain(candidatos.get(0)));
    }
}
