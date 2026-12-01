package ies.puesto.juegos.model;

public record ResumenCategoria(
        String genero,
        long totalJuegos) {
    @Override
    public String genero() {
        return genero;
    }

    @Override
    public long totalJuegos() {
        return totalJuegos;
    }
}
