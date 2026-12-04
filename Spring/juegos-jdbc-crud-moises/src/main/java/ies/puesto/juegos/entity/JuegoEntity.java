package ies.puesto.juegos.entity;

public class JuegoEntity {
    private final long idFila;
    private final String nombreFila;
    private final String categoriaFila;
    private final int precioFila;
    private final int minJugadoresFila;
    private final int maxJugadoresFila;
    private final int duracionFila;

    public JuegoEntity(
            long idFila,
            String nombreFila,
            String categoriaFila,
            int precioFila,
            int minJugadoresFila,
            int maxJugadoresFila,
            int duracionFila) {
        this.idFila = idFila;
        this.nombreFila = nombreFila;
        this.categoriaFila = categoriaFila;
        this.precioFila = precioFila;
        this.minJugadoresFila = minJugadoresFila;
        this.maxJugadoresFila = maxJugadoresFila;
        this.duracionFila = duracionFila;
    }
}
