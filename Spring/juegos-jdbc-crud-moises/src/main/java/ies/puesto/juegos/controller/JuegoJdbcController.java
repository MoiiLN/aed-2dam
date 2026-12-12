package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;

import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Qualifier;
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

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juegos")
public class JuegoJdbcController {
    private final IJuegoService service;

    public JuegoJdbcController(@Qualifier("juegosJdbcService") IJuegoService service) {
        this.service = service;
    }

    @GetMapping
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de juegos devuelta correctamente")
    })
    public List<JuegoResponse> listar() {
        return JuegoApiMapper.toResponses(service.listar());
    }

    @GetMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Juego encontrado correctamente"),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "404", description = "No existe ningún juego por ese id"),
    })
    public ResponseEntity<?> buscarPorId(@PathVariable("id") long id) {
        return ResponseEntity.of(service.buscarPorId(id).map(JuegoApiMapper::toApi));
    }

    @PostMapping
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "El juego se ha creado correctamente"),
            @ApiResponse(responseCode = "400", description = "El cuerpo es inválido"),
    })
    public ResponseEntity<JuegoResponse> crear(@RequestBody JuegoRequest request) {
        DatosJuego datosJuego = JuegoApiMapper.toDomain(request);
        Juego juego = service.crear(datosJuego);
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juego);
        if (juegoResponse != null) {
            return ResponseEntity.created(URI.create("/api/v1/juegos/" + juego.getIdentificador())).body(juegoResponse);
        }
        return ResponseEntity.badRequest().build();
    }
    @PutMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "El juego se ha actualizado"),
            @ApiResponse(responseCode = "400", description = "El ID o el cuerpo son inválidos"),
            @ApiResponse(responseCode = "404", description = "El juego que intentas actualizar no existe"),
    })
    public ResponseEntity<?> actualizar(
            @PathVariable("id") long id,
            @RequestBody JuegoRequest request) {
        DatosJuego datosJuego = JuegoApiMapper.toDomain(request);
        Optional<Juego> result = service.actualizar(id, datosJuego);
        if (result.isPresent()) {
            JuegoResponse response = JuegoApiMapper.toApi(result.get());
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Se ha eliminado el juego"),
            @ApiResponse(responseCode = "400", description = "El ID es inválido"),
            @ApiResponse(responseCode = "404", description = "No existe el juego que intentas eliminar")
    })
    public ResponseEntity<?> eliminar(@PathVariable("id") long id) {
        boolean result = service.eliminar(id);
        if (result) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/busquedas/nombre")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelven los juegos que coinciden"),
            @ApiResponse(responseCode = "400", description = "El filtro falta o es inválido")
    })
    public List<JuegoResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        return JuegoApiMapper.toResponses(service.buscarPorNombre(texto));
    }
    @GetMapping("/busquedas/categoria-y-duracion")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelven los juegos que coinciden"),
            @ApiResponse(responseCode = "400", description = "El filtro falta o es inválido")
    })
    public List<JuegoResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        return JuegoApiMapper.toResponses(service.buscarPorCategoriaYDuracion(categoria, maxMinutos));
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Se devuelven los juegos que coinciden"),
            @ApiResponse(responseCode = "400", description = "El filtro falta o es inválido"),
            @ApiResponse(responseCode = "404", description = "Ningún juego cumple los filtros")
    })
    public ResponseEntity<?> buscarMasBaratoParaGrupo(
            @RequestParam("jugadores") int jugadores,
            @RequestParam("maxMinutos") int maxMinutos) {
        Optional<Juego> result = service.buscarMasBaratoParaGrupo(jugadores, maxMinutos);
        if (result.isPresent()) {
            JuegoResponse response = JuegoApiMapper.toApi(result.get());
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }
}
