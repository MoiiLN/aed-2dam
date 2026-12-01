package ies.puesto.juegos.controller.api;

public record JuegoRequest(
        String nombre,
        String categoria,
        Integer precioCentimos,
        Integer minJugadores,
        Integer maxJugadores,
        Integer duracionMinutos) {

    @Override
    public String nombre() {
        return nombre;
    }

    @Override
    public String categoria() {
        return categoria;
    }

    @Override
    public Integer precioCentimos() {
        return precioCentimos;
    }

    @Override
    public Integer minJugadores() {
        return minJugadores;
    }

    @Override
    public Integer maxJugadores() {
        return maxJugadores;
    }

    @Override
    public Integer duracionMinutos() {
        return duracionMinutos;
    }
}
