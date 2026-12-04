package ies.puesto.juegos.controller.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record JuegoRequest(
        @NotBlank String nombre,
        @NotBlank String categoria,
        @Positive Integer precioCentimos,
        @Positive @Min(1) Integer minJugadores,
        @Positive Integer maxJugadores,
        @Positive @Min(1) Integer duracionMinutos) {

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
