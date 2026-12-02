package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import java.util.List;
import java.util.Optional;

public interface JuegoRepository {
    /**
     * Método que se encarga de listar todos los juegos existentes en la bdd.
     * @return List<Juego> una lista de juegos.
     */
    List<Juego> listar();

    /**
     * Método que se encarga de devolver el juego que estás buscando en la bdd a través de su identificador.
     * @param id de tipo long.
     * @return Optional<Juego> puede devolver el juego que buscas o si no fuese encontrado, devolver un Optional vacío.
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Método que se responsabiliza de la creación de un juego en la bdd a través de los datos que almacena el objeto NuevoJuego (será necesaria la construcción de la id sin la bdd).
     * @param juego de tipo NuevoJuego
     * @return Juego, devuelve el juego creado.
     */
    Juego crear(NuevoJuego juego);

    /**
     *
     * @param juego
     * @return
     */
    boolean actualizar(Juego juego);
    boolean eliminar(long id);
    List<Juego> buscarPorNombre(String texto);
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);
    List<Juego> buscarParaGrupo(int jugadores);
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);
    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
