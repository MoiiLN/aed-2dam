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
     * Método que se responsabiliza de la actualización de un juego en la bdd a través del propio objeto Juego.
     * @param juego de tipo Juego
     * @return boolean
     */
    boolean actualizar(Juego juego);

    /**
     * Método que se responsabiliza de la eliminación de un juego en la bdd a través de su id.
     * @param id
     * @return boolean
     */
    boolean eliminar(long id);

    /**
     * Método que permite buscar un juego por su nombre.
     * @param texto de tipo String
     * @return Lista de juegos.
     */
    List<Juego> buscarPorNombre(String texto);

    /**
     * Método que busca por el precio y duración de un juego.
     * @param desde tipo int
     * @param hasta tipo int
     * @param maxMinutos tipo int
     * @return Lista de juegos
     */
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);

    /**
     *
     * @param jugadores tipo int
     * @return Lista de juegos
     */
    List<Juego> buscarParaGrupo(int jugadores);

    /**
     *
     * @param categoria
     * @return
     */
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);

    /**
     * Método que permite buscar a través de la cantidad de la cantidad de juegos que tiene una categoría
     * @param minimo tipo int
     * @return Lista de ResumenCategoria
     */
    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
