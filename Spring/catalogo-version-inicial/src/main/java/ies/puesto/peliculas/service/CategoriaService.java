package ies.puesto.peliculas.service;

import ies.puesto.peliculas.repository.ICategoriaRepository;
import ies.puesto.peliculas.model.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("categoriaOrmService")
@Transactional(readOnly = true)
public class CategoriaService implements ICategoriaService {
    private final ICategoriaRepository repositorio;

    public CategoriaService(ICategoriaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Categoria> listar() {
        return repositorio.buscarTodos();
    }

    public Categoria obtener(Long idCategoria) {
        return repositorio.obtener(idCategoria);
    }

    @Override
    public Categoria crear(Long idCategoria, String nombre) {
        return null;
    }

    @Override
    public Categoria editar(Long idCategoria, String nombre) {
        return null;
    }

    @Override
    public void eliminar(Long idCategoria) {

    }
}
