package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }
    public List<Pokemom> buscarPorEntrenadorId(Long entrenadorId) {
        // REGLAS DE NEGOCIO Y VALIDACIONES
        
        //1.- Comprobar que el ID del entrenador existe
        if (!entrenadorRepository.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("El ID del entrenador es inválido");
        }
        //2.- Obtener del repositorio de Pokémon todos los Pokémon que tengan ese entrenadorId
        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }
    
}