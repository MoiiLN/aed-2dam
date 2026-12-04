package ies.puesto.juegos.controller;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juegos")
@Tag(name = "Juegos Jdbc", description = "Operaciones CRUD de juegos en la bdd con jdbc.")
public class JuegoJdbcController {
    private final IJuegoService servicio;

    public JuegoJdbcController(@Qualifier("juegoJdbcService") IJuegoService servicio) {
        this.servicio = servicio;
    }
    @GetMapping
    @Operation(summary = "Listado de juegos en la bdd con JDBC")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se obtiene el listado de tareas."),
    })
    public List<JuegoResponse> listar() {
        return JuegoApiMapper.toResponses(servicio.listar());
    }
    @GetMapping("/{id}")
    @Operation(summary = "Obtener un juego a través de su id en la bdd con jdbc.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se obtiene el juego en cuestión."),
            @ApiResponse(responseCode = "404", description = "No existe un juego con esa id.")
    })
    public ResponseEntity<?> buscarPorId(@PathVariable long id) {
        return ResponseEntity.of(servicio.buscarPorId(id).map(JuegoApiMapper::toApi));
    }

    @PostMapping
    @Operation(summary = "Crear una juego en la bdd con jdbc.")
    @ApiResponse(responseCode = "201", description = "Se ha creado el juego correctamente.")
    public ResponseEntity<JuegoResponse> crear(@Valid @RequestBody JuegoRequest request) {
        DatosJuego datosJuego = JuegoApiMapper.toDomain(request);
        Juego juego = servicio.crear(datosJuego);
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juego);
        if (juegoResponse != null) {
            return ResponseEntity.created(URI.create("/api/v1/juegos/" + juego.getIdentificador())).body(juegoResponse);
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un juego en la bdd con jdbc.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se ha actualizado el juego correctamente."),
            @ApiResponse(responseCode = "404", description = "El juego que intentas actualizar no existe.")
    })
    public ResponseEntity<?> actualizar(@PathVariable long id, @Valid @RequestBody JuegoRequest request) {
        DatosJuego datosJuego = JuegoApiMapper.toDomain(request);
        Optional<Juego> result = servicio.actualizar(id, datosJuego);
        if (result.isPresent()) {
            JuegoResponse response = JuegoApiMapper.toApi(result.get());
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un juego de la bdd con jdbc.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "El juego se ha eliminado correctamente."),
            @ApiResponse(responseCode = "404", description = "La tarea no existe.")
    })
    public ResponseEntity<?> eliminar(@PathVariable long id) {
        boolean result = servicio.eliminar(id);
        if (result) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/por-nombre")
    @Operation(summary = "Obtener un juego a través de su nombre en la bdd.")
    public List<JuegoResponse> buscarPorNombre(@NotBlank @RequestParam String texto) {
        return JuegoApiMapper.toResponses(servicio.buscarPorNombre(texto));
    }

    @GetMapping("/busquedas/por-precio-y-duracion")
    @Operation(summary = "Obtener un juego a través de su precio y su duración.")
    public List<JuegoResponse> buscarPorPrecioYDuracion(@RequestParam int desde, @RequestParam int hasta, @RequestParam int maxMinutos) {
        return JuegoApiMapper.toResponses(servicio.buscarPorPrecioYDuracion(desde, hasta, maxMinutos));
    }

    @GetMapping("/busquedas/para-grupo")
    public List<JuegoResponse> buscarParaGrupo(@RequestParam int jugadores) {
        return JuegoApiMapper.toResponses(servicio.buscarParaGrupo(jugadores));
    }

    @GetMapping("/busquedas/mas-corto")
    public ResponseEntity<?> buscarMasCortoDeCategoria(@RequestParam String categoria) {
        Optional<Juego> result = servicio.buscarMasCortoDeCategoria(categoria);
        if (result.isPresent()) {
            JuegoResponse response = JuegoApiMapper.toApi(result.get());
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/resumen-categorias")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(@RequestParam int minimo) {
        return JuegoApiMapper.toListApi(servicio.buscarCategoriasConMinimoDeJuegos(minimo));
    }
}
