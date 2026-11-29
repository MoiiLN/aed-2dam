package aula.tareas.repository;

import aula.tareas.modelo.Tarea;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/** CRUD compartido por los formatos de fichero, con lectura del fichero en cada operación. */
abstract class RepositorioTareaFichero implements ITareaRepository {
    abstract List<Tarea> readAll();
    abstract void writeAll(List<Tarea> tareas);
    private final AtomicLong secuencia = new AtomicLong();

    @Override
    public synchronized List<Tarea> findAll() {
        // TODO: Leer el documento XML y recuperar sus tareas.
        return readAll();
    }

    @Override
    public synchronized Optional<Tarea> findById(long id) {
        // TODO: Buscar una tarea por identificador.
        List<Tarea> tareas = findAll();
        for (Tarea tarea : tareas) {
            if (tarea.identificador().equals(id)) {
                return Optional.of(tarea);
            }
        }
        return Optional.empty();
    }

    @Override
    public synchronized Tarea create(Tarea tarea) {
        long id = secuencia.incrementAndGet();
        Tarea nuevaTarea = new Tarea(id, tarea.nombre());
        List<Tarea> tareas = findAll();
        tareas.add(nuevaTarea);
        writeAll(tareas);
        return nuevaTarea;
    }

    @Override
    public synchronized Optional<Tarea> update(Tarea tarea) {
        // TODO: Actualizar una tarea existente.
        List<Tarea> tareas = findAll();
            for (int i = 0; i < tareas.size(); i++) {
                if (tareas.get(i).identificador().equals(tarea.identificador())) {
                    tareas.set(i, tarea);
                    writeAll(tareas);
                    return Optional.of(tarea);
                }
            }
        return Optional.of(tarea);
    }

    @Override
    public synchronized boolean delete(long id) {
        List<Tarea> tareas = findAll();
        // TODO: Eliminar la tarea y comunicar si existía.
        boolean deleted = tareas.removeIf(t -> t.identificador() == id);
        if (deleted) {
            writeAll(tareas);
        }
        return deleted;
    }
}
