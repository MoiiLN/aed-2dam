package ies.puesto.juegos.model;

public  class Juego {
    private  long identificador;
    private  String titulo;
    private  String genero;
    private  int costeEnCentimos;
    private  int jugadoresMinimos;
    private  int jugadoresMaximos;
    private  int minutosDePartida;

    public long getIdentificador() {
        return identificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getCosteEnCentimos() {
        return costeEnCentimos;
    }

    public int getJugadoresMinimos() {
        return jugadoresMinimos;
    }

    public int getJugadoresMaximos() {
        return jugadoresMaximos;
    }

    public int getMinutosDePartida() {
        return minutosDePartida;
    }
}
