package ies.puesto.peliculas.service;

import ies.puesto.peliculas.model.Actor;
import ies.puesto.peliculas.model.Categoria;
import ies.puesto.peliculas.model.DatosActor;

import java.util.List;

public interface ICategoriaService {
    List<Categoria> listar();
    Categoria obtener(Long idCategoria);
    Categoria crear(Long idCategoria, String nombre); //
    Categoria editar(Long idCategoria, String nombre); //
    void eliminar(Long idCategoria);
}
