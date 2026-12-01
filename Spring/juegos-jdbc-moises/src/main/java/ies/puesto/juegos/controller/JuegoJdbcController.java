package ies.puesto.juegos.controller;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/juegos")
@Tag(name = "Juegos Jdbc", description = "Operaciones CRUD de juegos en la bdd con jdbc.")
public class JuegoJdbcController {
    IJuegoService servicio;

    public JuegoJdbcController(@Qualifier("juegoJdbcService") IJuegoService servicio) {
        this.servicio = servicio;
    }
    @GetMapping
    @Operation(summary = "Listado de juegos en la bdd con JDBC")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se obtiene el listado de tareas."),
    })
    public List<JuegoResponse> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
    @GetMapping("/{id}")
    @Operation(summary = "Obtener un juego a través de su id en la bdd con jdbc.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se obtiene el juego en cuestión."),
            @ApiResponse(responseCode = "404", description = "No existe un juego con esa id.")
    })
    public ResponseEntity<?> buscarPorId(@PathVariable long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PostMapping
    @Operation(summary = "Crear una juego en la bdd con jdbc.")
    @ApiResponse(responseCode = "201", description = "Se ha creado el juego correctamente.")
    public ResponseEntity<JuegoResponse> crear(@RequestBody JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un juego en la bdd con jdbc.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se ha actualizado el juego correctamente."),
            @ApiResponse(responseCode = "404", description = "El juego que intentas actualizar no existe.")
    })
    public ResponseEntity<?> actualizar(long id,JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un juego de la bdd con jdbc.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "El juego se ha eliminado correctamente."),
            @ApiResponse(responseCode = "404", description = "La tarea no existe.")
    })
    public ResponseEntity<?> eliminar(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping()
    @Operation(summary = "Obtener un juego a través de su nombre en la bdd.")
    public List<JuegoResponse> buscarPorNombre(@RequestBody String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping()
    @Operation(summary = "Obtener un juego a través de su precio y su duración.")
    public List<JuegoResponse> buscarPorPrecioYDuracion(int desde,int hasta,int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

  
    public List<JuegoResponse> buscarParaGrupo(int jugadores) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> buscarMasCortoDeCategoria(String categoria) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/resumen-categorias")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(int minimo) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
