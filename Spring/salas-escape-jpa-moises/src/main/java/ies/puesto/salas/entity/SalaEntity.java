package ies.puesto.salas.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class SalaEntity {

    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id // jakarta.persistence ! spring
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "tematica")
    private String tematica;

    @Column(name = "precio_centimos")
    private int precioCentimos;

    @Column(name = "min_jugadores")
    private int minJugadores;

    @Column(name = "max_jugadores")
    private int maxJugadores;

    @Column(name = "duracion_minutos")
    private int duracionMinutos;

    protected SalaEntity() {
    }

    public SalaEntity(String nombre, String tematica, int precioCentimos,
            int minJugadores, int maxJugadores, int duracionMinutos) {
        this.nombre = nombre;
        this.tematica = tematica;
        this.precioCentimos = precioCentimos;
        this.minJugadores = minJugadores;
        this.maxJugadores = maxJugadores;
        this.duracionMinutos = duracionMinutos;
    }

    public void actualizarDatos(String nombre, String tematica, int precioCentimos,
            int minJugadores, int maxJugadores, int duracionMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTematica() {
        return tematica;
    }

    public int getPrecioCentimos() {
        return precioCentimos;
    }

    public int getMinJugadores() {
        return minJugadores;
    }

    public int getMaxJugadores() {
        return maxJugadores;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTematica(String tematica) {
        this.tematica = tematica;
    }

    public void setPrecioCentimos(int precioCentimos) {
        this.precioCentimos = precioCentimos;
    }

    public void setMinJugadores(int minJugadores) {
        this.minJugadores = minJugadores;
    }

    public void setMaxJugadores(int maxJugadores) {
        this.maxJugadores = maxJugadores;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }
}
