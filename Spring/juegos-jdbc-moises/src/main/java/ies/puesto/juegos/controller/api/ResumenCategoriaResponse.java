package ies.puesto.juegos.controller.api;

public record ResumenCategoriaResponse(
        String categoria,
        long cantidad) {

    @Override
    public String categoria() {
        return categoria;
    }

    @Override
    public long cantidad() {
        return cantidad;
    }
}
