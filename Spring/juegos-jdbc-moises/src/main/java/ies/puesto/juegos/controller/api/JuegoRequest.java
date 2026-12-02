package ies.puesto.juegos.controller.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record JuegoRequest(
        @NotBlank String nombre,
        @NotBlank String categoria,
        Integer precioCentimos,
        @Min(1) Integer minJugadores,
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
