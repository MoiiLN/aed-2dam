package ies.puesto.talleres.controller;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
import ies.puesto.talleres.entity.TallerEntity;
import ies.puesto.talleres.mapper.TallerApiMapper;
import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import ies.puesto.talleres.service.ITallerService;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/talleres")
public class TallerJpaController {

    private final ITallerService service;

    public TallerJpaController(@Qualifier("tallerJpaService") ITallerService service) {
        this.service = service;
    }

    @GetMapping
    public List<TallerResponse> listar() {
        List<Taller> tallerList = service.listar();
        List<TallerResponse> tallerResponses = new ArrayList<>();
        for (Taller taller : tallerList) {
            tallerResponses.add(TallerApiMapper.toApi(taller));
        }
        return tallerResponses;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TallerResponse> buscarPorId(@PathVariable("id") long id) {
        Optional<Taller> tallerOptional = service.buscarPorId(id);
        if (tallerOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty()); //
        }
        TallerResponse tallerResponse = TallerApiMapper.toApi(tallerOptional.get());
        return ResponseEntity.of(Optional.of(tallerResponse));
    }

    @PostMapping
    public ResponseEntity<TallerResponse> crear(@RequestBody TallerRequest request) {
        if(false) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        DatosTaller datosTaller = TallerApiMapper.toDomain(request);
        Taller taller = service.crear(datosTaller);
        TallerResponse response = TallerApiMapper.toApi(taller);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallerResponse> actualizar(
            @PathVariable("id") long id,
            @RequestBody TallerRequest request) {
        DatosTaller datos = TallerApiMapper.toDomain(request);
        Optional<Taller> tallerOptional = service.actualizar(id, datos);
        if (tallerOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        TallerResponse response = TallerApiMapper.toApi(tallerOptional.get());
        return ResponseEntity.of(Optional.of(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TallerResponse> eliminar(@PathVariable("id") long id) {
        boolean respuesta = service.eliminar(id);
        if (!respuesta) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/busquedas/nombre")
    public List<TallerResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        List<Taller> tallerList = service.buscarPorNombre(texto);
        return service.buscarPorNombre(texto).stream().map(TallerApiMapper::toApi).toList();
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<TallerResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        return TallerApiMapper.toResponses(service.buscarPorCategoriaYDuracion(categoria, maxMinutos));
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public ResponseEntity<TallerResponse> buscarMasBaratoParaGrupo(
            @RequestParam("participantes") int participantes,
            @RequestParam("maxMinutos") int maxMinutos) {
        Optional<Taller> optionalTaller = service.buscarMasBaratoParaGrupo(participantes, maxMinutos);
        if (optionalTaller.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        TallerResponse response = TallerApiMapper.toApi(optionalTaller.get());
        return ResponseEntity.ok(response);
    }
}
