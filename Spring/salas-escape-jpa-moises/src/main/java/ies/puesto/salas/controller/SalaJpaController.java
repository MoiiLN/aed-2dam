package ies.puesto.salas.controller;

import ies.puesto.salas.api.SalaRequest;
import ies.puesto.salas.api.SalaResponse;
import ies.puesto.salas.mapper.SalaApiMapper;
import ies.puesto.salas.model.DatosSala;
import ies.puesto.salas.model.Sala;
import ies.puesto.salas.service.ISalaService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/salas")
public class SalaJpaController {
    private final ISalaService service;

    public SalaJpaController(@Qualifier("salasJpaService") ISalaService service) {
        this.service = service;
    }

    @GetMapping
    @ApiResponse(responseCode = "200", description = "Se devuelven las salas existentes")
    public List<SalaResponse> listar() {
        return SalaApiMapper.toApis(service.listar());
    }

    @GetMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelve la sala que buscas."),
            @ApiResponse(responseCode = "400", description = "El ID insertado es inválido."),
            @ApiResponse(responseCode = "404", description = "No existe una sala con esa ID."),
    })
    public ResponseEntity<SalaResponse> buscarPorId(@PathVariable("id") long id) {
        Optional<Sala> result = service.buscarPorId(id);
        if (result.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        return ResponseEntity.of(Optional.of(SalaApiMapper.toApi(result.get())));
    }

    @PostMapping
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Se ha creado la sala con éxito."),
            @ApiResponse(responseCode = "400", description = "El cuerpo que has enviado es inválido."),
    })
    public ResponseEntity<SalaResponse> crear(@Valid @RequestBody SalaRequest request) {
        if (false) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        DatosSala datos = SalaApiMapper.toDomain(request);
        Sala sala = service.crear(datos);
        SalaResponse response = SalaApiMapper.toApi(sala);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se ha actualizado la sala con éxito."),
            @ApiResponse(responseCode = "400", description = "El ID o cuerpo insertado es inválido."),
            @ApiResponse(responseCode = "404", description = "No existe una sala con esa ID."),
    })
    public ResponseEntity<SalaResponse> actualizar(@Valid
            @PathVariable("id") long id,
            @RequestBody SalaRequest request) {
        DatosSala datos = SalaApiMapper.toDomain(request);
        Optional<Sala> tallerOptional = service.actualizar(id, datos);
        if (tallerOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        return ResponseEntity.of(Optional.of(SalaApiMapper.toApi(tallerOptional.get())));
    }

    @DeleteMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Se ha eliminado la sala con éxito."),
            @ApiResponse(responseCode = "400", description = "El ID insertado es inválido."),
            @ApiResponse(responseCode = "404", description = "No existe una sala con esa ID."),
    })
    public ResponseEntity<SalaResponse> eliminar(@PathVariable("id") long id) {
        boolean result = service.eliminar(id);
        if (result) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/nombre")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelve la sala que buscas."),
            @ApiResponse(responseCode = "400", description = "Falta algún filtro o es inválido."),
    })
    public List<SalaResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        return SalaApiMapper.toApis(service.buscarPorNombre(texto));
    }

    @GetMapping("/busquedas/tematica-y-duracion")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelve la sala que cumple los filtros."),
            @ApiResponse(responseCode = "400", description = "Falta algún filtro o es inválido."),
    })
    public List<SalaResponse> buscarPorTematicaYDuracion(
            @RequestParam("tematica") String tematica,
            @RequestParam("maxMinutos") int maxMinutos) {
        return SalaApiMapper.toApis(service.buscarPorTematicaYDuracion(tematica, maxMinutos));
    }

    @GetMapping("/busquedas/mas-barata-para-grupo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelve la sala que cumple los filtros."),
            @ApiResponse(responseCode = "400", description = "Falta algún filtro o es inválido."),
            @ApiResponse(responseCode = "404", description = "No existe ninguna sala que cumpla esos requisitos."),
    })
    public ResponseEntity<SalaResponse> buscarMasBarataParaGrupo(
            @RequestParam("jugadores") int jugadores,
            @RequestParam("maxMinutos") int maxMinutos) {
        Optional<Sala> salaOptional = service.buscarMasBarataParaGrupo(jugadores, maxMinutos);
        if (salaOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        return ResponseEntity.of(Optional.of(SalaApiMapper.toApi(salaOptional.get())));
    }
}
