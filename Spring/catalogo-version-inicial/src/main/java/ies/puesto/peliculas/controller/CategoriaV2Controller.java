package ies.puesto.peliculas.controller;

import ies.puesto.peliculas.controller.api.*;
import ies.puesto.peliculas.mapper.ActorMapper;
import ies.puesto.peliculas.mapper.CategoriaMapper;
import ies.puesto.peliculas.model.Actor;
import ies.puesto.peliculas.model.DatosActor;
import ies.puesto.peliculas.service.ActorService;
import ies.puesto.peliculas.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Categorías")
@RestController
@RequestMapping("/api/v2/categorias")
public class CategoriaV2Controller {
    private final CategoriaService servicio;

    public CategoriaV2Controller(@Qualifier("categoriaOrmService") CategoriaService servicio) {
        this.servicio = servicio;
    }
    @Operation(summary = "Eliminar actor")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Se ha eliminado la categoría correctamente."),
            @ApiResponse(responseCode = "400", description = "La Id de la categoría es inválida."),
            @ApiResponse(responseCode = "404", description = "No existe la categoría.")
    })
    @DeleteMapping("/{idCategoria}")
    public void eliminar(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,32}") String idCategoria) {
        servicio.eliminar(idCategoria);
    }
    @Operation(summary = "Editar categoría")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Categoría editada correctamente."),
            @ApiResponse(responseCode = "400", description = "La Id de la categoría es inválida."),
            @ApiResponse(responseCode = "404", description = "No existe la categoría.")
    })
    @PutMapping("/{idCategoria}")
    public CategoriaResponse editar(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,32}") String idActor, @RequestBody CategoriaRequest peticion) {
        DatosActor datos = ActorMapper.toDatosActor(peticion);
        Actor actor = servicio.editar(idActor, datos);
        return ActorMapper.toApi(actor);
    }

    @Operation(summary = "Crear actor")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Categoría creada correctamente."),
            @ApiResponse(responseCode = "400", description = "La Id de la categoría es inválida."),
            @ApiResponse(responseCode = "404", description = "No existe la categoría.")
    })
    @PutMapping
    public CategoriaResponse crear(@RequestBody CategoriaRequest peticion) {
        DatosActor datos = ActorMapper.RequestToDatos(peticion);
        Actor actor = servicio.crear(peticion.idActor(), datos);
        return ActorMapper.toApi(actor);
    }
}
