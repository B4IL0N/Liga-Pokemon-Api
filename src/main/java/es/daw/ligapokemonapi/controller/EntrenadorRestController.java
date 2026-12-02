package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {     // ← devolvemos la entidad

        List<Entrenador> entrenadores = entrenadorService.listAll();
        List<EntrenadorResponse> entrenadoresResponse = new ArrayList<>();


        // FORMA 1: IMPERATIVA
//        for (Entrenador entrenador : entrenadores) {
//            entrenadoresResponse.add(entrenadorMapper.toDto(entrenador));
//        }

        // FORMA 2: IMPERATIVA CON LAMBDA
        entrenadores.forEach(entrenador ->
                entrenadoresResponse.add(entrenadorMapper.toDto(entrenador))
        );

        // FORMA 3: DECLARATIVA CON STREAM ???
//        entrenadoresResponse = entrenadores.stream()
//                .map(entrenadorMapper::toDto)
//                .collect(java.util.stream.Collectors.toList());
//
//        return ResponseEntity.ok(entrenadoresResponse);
        return null;
    }
}