package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;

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

import java.util.List;

@RestController
@RequestMapping("/api/v1/juegos")
public class JuegoJdbcController {
    private final IJuegoService service;

    public JuegoJdbcController(@Qualifier("juegosJdbcService") IJuegoService service) {
        this.service = service;
    }

    @GetMapping
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "")
    })
    public List<JuegoResponse> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/{id}")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "")
    })
    public ResponseEntity<?> buscarPorId(@PathVariable("id") long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PostMapping
    public ResponseEntity<JuegoResponse> crear(@RequestBody JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable("id") long id,
            @RequestBody JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/nombre")
    public List<JuegoResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<JuegoResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public ResponseEntity<?> buscarMasBaratoParaGrupo(
            @RequestParam("jugadores") int jugadores,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
