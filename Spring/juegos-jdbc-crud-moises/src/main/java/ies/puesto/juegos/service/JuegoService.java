package ies.puesto.juegos.service;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.List;
import java.util.Optional;

public class JuegoService implements IJuegoService {
    @Override
    public List<Juego> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Juego crear(DatosJuego datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public boolean eliminar(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
