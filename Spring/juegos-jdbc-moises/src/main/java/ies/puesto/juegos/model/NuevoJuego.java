package ies.puesto.juegos.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record NuevoJuego(
        @NotBlank String titulo,
        @NotBlank String genero,
        int costeEnCentimos,
        @Min(1) int jugadoresMinimos,
        int jugadoresMaximos,
        int minutosDePartida) {

    @Override
    public String titulo() {
        return titulo;
    }

    @Override
    public String genero() {
        return genero;
    }

    @Override
    public int costeEnCentimos() {
        return costeEnCentimos;
    }

    @Override
    public int jugadoresMinimos() {
        return jugadoresMinimos;
    }

    @Override
    public int jugadoresMaximos() {
        return jugadoresMaximos;
    }

    @Override
    public int minutosDePartida() {
        return minutosDePartida;
    }
}
