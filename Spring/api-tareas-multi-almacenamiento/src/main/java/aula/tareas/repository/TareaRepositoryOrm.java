package aula.tareas.repository;

import aula.tareas.entity.TareaEntityOrm;
import aula.tareas.mapper.TareaMapperOrm;
import aula.tareas.modelo.Tarea;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Qualifier("tareaRepositoryOrm")
public class TareaRepositoryOrm implements ITareaRepository {
    private final ITareaRepositoryJpa jpa;

    public TareaRepositoryOrm(ITareaRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Tarea> findAll() {
        // TODO: Recuperar las tareas de este almacenamiento.
        List<Tarea> tareas = new ArrayList<>();
        List<TareaEntityOrm> tareasOrm = jpa.findAll();
        for (TareaEntityOrm tareaOrm : tareasOrm) {
            tareas.add(TareaMapperOrm.toDomain(tareaOrm));
        }
        return tareas;
    }

    @Override
    public Optional<Tarea> findById(long id) {
        // TODO: Buscar una tarea por identificador.
        Optional<TareaEntityOrm> tareaOrm = jpa.findById(id);
        if (tareaOrm.isPresent()) {
            return Optional.of(TareaMapperOrm.toDomain(tareaOrm.get()));
        }
        return Optional.empty();
    }

    @Override
    public Tarea create(Tarea tarea) {
        TareaEntityOrm tareaOrm = TareaMapperOrm.toEntity(tarea);
        TareaEntityOrm tareaGuardada = jpa.save(tareaOrm);
        return TareaMapperOrm.toDomain(tareaGuardada);
    }

    @Override
    public Optional<Tarea> update(Tarea tarea) {
        // TODO: Actualizar una tarea existente.
        Optional<Tarea> findTarea = findById(tarea.identificador());
        if (findTarea.isPresent()) {
            TareaEntityOrm tareaOrm = TareaMapperOrm.toEntity(tarea);
            Tarea result = TareaMapperOrm.toDomain(jpa.save(tareaOrm));
            return Optional.of(result);
        }
        return Optional.empty();
    }

    @Override
    public boolean delete(long id) {
        // TODO: Eliminar la tarea y comunicar si existía.
        Optional<Tarea> findTarea = findById(id);
        if (findTarea.isPresent()) {
            jpa.deleteById(id);
            return true;
        }
        return false;
    }
}
